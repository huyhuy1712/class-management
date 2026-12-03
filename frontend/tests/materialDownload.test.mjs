import test from 'node:test'
import assert from 'node:assert/strict'
import { getMaterialDownloadName, getMaterialDownloadUrl, getMaterialPreviewUrl } from '../src/pages/teacher/materials/helpers/materialDownload.js'

test('preserves the original filename regardless of the material title', () => {
  assert.equal(getMaterialDownloadName('Bài tập tuần 1', 'De-kiem-tra-cuoi-ky.xlsx'), 'De-kiem-tra-cuoi-ky.xlsx')
  assert.equal(getMaterialDownloadName('Bài tập tuần 1.xlsx', 'test.xlsx'), 'test.xlsx')
})

test('sanitizes the original filename and falls back to the title when missing', () => {
  assert.equal(getMaterialDownloadName('Bài tập', 'Bài: tập/tuần?.pdf'), 'Bài_ tập_tuần_.pdf')
  assert.equal(getMaterialDownloadName('Tên tài liệu', ''), 'Tên tài liệu')
  assert.equal(getMaterialDownloadName('', ''), 'document')
})

test('sets the requested download name on a valid file URL', () => {
  const result = new URL(getMaterialDownloadUrl('https://storage.example/material.xlsx?token=abc', 'Bài tập.xlsx', 'https://app.example'))
  assert.equal(result.searchParams.get('token'), 'abc')
  assert.equal(result.searchParams.get('download'), 'Bài tập.xlsx')
})

test('rejects unsafe file URL protocols', () => {
  assert.equal(getMaterialDownloadUrl('javascript:alert(1)', 'file.xlsx', 'https://app.example'), null)
})

test('returns a safe PDF preview URL without forcing a download', () => {
  assert.equal(
    getMaterialPreviewUrl('https://storage.example/document.pdf?token=abc', 'https://app.example'),
    'https://storage.example/document.pdf?token=abc',
  )
})
