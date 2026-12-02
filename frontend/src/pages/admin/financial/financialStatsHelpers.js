export function getDefaultFinancialRange(now = new Date()) {
  const toMonth = `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, '0')}`
  const from = new Date(now.getFullYear(), now.getMonth() - 11, 1)
  const fromMonth = `${from.getFullYear()}-${String(from.getMonth() + 1).padStart(2, '0')}`
  return { fromMonth, toMonth }
}

export function isValidFinancialRange(fromMonth, toMonth, currentMonth) {
  if (!fromMonth || !toMonth || fromMonth > toMonth || toMonth > currentMonth) return false
  const [fromYear, fromMonthNumber] = fromMonth.split('-').map(Number)
  const [toYear, toMonthNumber] = toMonth.split('-').map(Number)
  return (toYear - fromYear) * 12 + toMonthNumber - fromMonthNumber < 36
}

export function formatVnd(value) {
  return `${new Intl.NumberFormat('vi-VN').format(value ?? 0)} ₫`
}

export function formatMonthLabel(value) {
  const [year, month] = value.split('-')
  return `Tháng ${Number(month)} năm ${year}`
}
