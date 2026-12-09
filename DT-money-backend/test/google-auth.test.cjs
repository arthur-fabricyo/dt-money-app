const assert = require('node:assert/strict');
const { test } = require('node:test');
const fastify = require('fastify');
const { createClient } = require('@libsql/client');
const { registerHostedAuth } = require('../src/hosted-auth.ts');
const { createHash } = require('node:crypto');

test('Google login rejects invalid identities and preserves the same account for a stable subject', async () => {
  const db = createClient({ url: ':memory:' });
  const app = fastify();
  try {
    await registerHostedAuth(app, db, 'a-test-only-secret-with-at-least-32-characters', {
      googleClientId: 'test-client',
      verifyGoogle: async (token) => token === 'valid' ? { sub: 'stable-subject', email: 'person@gmail.com', email_verified: true, name: 'Person' } : null,
    });
    const request = (idToken) => app.inject({ method: 'POST', url: '/auth/google', payload: { idToken } });
    assert.equal((await request('invalid')).statusCode, 401);
    const reserved = `google-${createHash('sha256').update('stable-subject').digest('hex')}@identity.invalid`;
    const registration = await app.inject({ method: 'POST', url: '/auth/register', payload: { name: 'Other', email: reserved, password: 'password 123' } });
    assert.equal(registration.statusCode, 422);
    const first = await request('valid');
    assert.equal(first.statusCode, 200);
    const second = await request('valid');
    assert.equal(second.json().user.id, first.json().user.id);
    assert.ok(first.json().token);
  } finally { await app.close(); db.close(); }
});
