export function getMaterialDownloadName(title, fileName) {
  const unsafeCharacters = '<>:"/\\|?*'
  const sanitize = (value) => Array.from(String(value ?? '').trim(), (character) =>
    unsafeCharacters.includes(character) || character.charCodeAt(0) < 32 ? '_' : character,
  ).join('').replace(/[. ]+$/g, '')
  const safeFileName = sanitize(fileName)
  if (safeFileName) return safeFileName

  return sanitize(title) || 'document'
}

export function getMaterialDownloadUrl(fileUrl, fileName, baseUrl = globalThis.location?.origin) {
  if (!fileUrl) return null

  try {
    const url = new URL(fileUrl, baseUrl)
    if (!['http:', 'https:'].includes(url.protocol)) return null
    url.searchParams.set('download', fileName)
    return url.href
  } catch {
    return null
  }
}

export function getMaterialPreviewUrl(fileUrl, baseUrl = globalThis.location?.origin) {
  if (!fileUrl) return null

  try {
    const url = new URL(fileUrl, baseUrl)
    return ['http:', 'https:'].includes(url.protocol) ? url.href : null
  } catch {
    return null
  }
}
