import { useState } from 'react'
import {
  BadgeDollarSign,
  CalendarDays,
  ChartColumnIncreasing,
  Crown,
  ReceiptText,
  RotateCcw,
  UsersRound,
} from 'lucide-react'

import FrogLoading from '../../../utils/FrogLoading'
import useResourceQuery from '../../../query/useResourceQuery'
import {
  formatMonthLabel,
  formatVnd,
  getDefaultFinancialRange,
  isValidFinancialRange,
} from './financialStatsHelpers'

function SummaryCard({ icon: Icon, tone, label, value, note, loading }) {
  return (
    <article className="admin-stat-card">
      <div className={`admin-stat-card__icon ${tone}`}><Icon size={21} strokeWidth={1.8} /></div>
      <span>{label}</span>
      <strong>{loading ? <FrogLoading compact label="" /> : value}</strong>
      <small>{note}</small>
    </article>
  )
}

function monthInputValue(date) {
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}`
}

export default function AdminFinancePage() {
  const currentMonth = monthInputValue(new Date())
  const [range, setRange] = useState(() => getDefaultFinancialRange())
  const [draftRange, setDraftRange] = useState(range)
  const [filterError, setFilterError] = useState('')
  const query = useResourceQuery('adminFinancialStats', [range.fromMonth, range.toMonth], {
    errorMessage: 'Không thể tải thống kê tài chính. Vui lòng thử lại.',
  })

  const months = query.data?.months ?? []
  const vipRevenue = months.reduce((total, item) => total + item.vipRevenueVnd, 0)
  const pointsRevenue = months.reduce((total, item) => total + item.pointsRevenueVnd, 0)
  const totalRevenue = vipRevenue + pointsRevenue
  const maxMonthlyRevenue = Math.max(
    0,
    ...months.map((item) => item.vipRevenueVnd + item.pointsRevenueVnd),
  )
  const validRange = isValidFinancialRange(draftRange.fromMonth, draftRange.toMonth, currentMonth)

  const updateDraft = (key, value) => {
    setDraftRange((current) => ({ ...current, [key]: value }))
    setFilterError('')
  }

  const applyRange = (event) => {
    event.preventDefault()
    if (!validRange) {
      setFilterError('Chọn khoảng tháng hợp lệ, không quá 36 tháng và không vượt quá tháng hiện tại.')
      return
    }
    setRange(draftRange)
  }

  const resetRange = () => {
    const defaults = getDefaultFinancialRange()
    setRange(defaults)
    setDraftRange(defaults)
    setFilterError('')
  }

  return (
    <div className="space-y-6">
      <header className="flex flex-wrap items-end justify-between gap-4">
        <div>
          <span className="admin-eyebrow">DOANH THU & GÓI VIP</span>
          <h2 className="m-0 text-2xl font-extrabold tracking-tight text-[#18301D] sm:text-3xl">
            Thống kê tài chính
          </h2>
          <p className="mt-2 text-sm text-slate-500">
            Theo dõi hóa đơn đã thanh toán và tài khoản VIP.
          </p>
        </div>
        {query.isFetching && query.data && (
          <span role="status" className="text-xs text-slate-500">Đang cập nhật số liệu…</span>
        )}
      </header>

      <form onSubmit={applyRange} className="rounded-2xl border border-emerald-100 bg-white p-5 shadow-sm">
        <div className="grid gap-4 md:grid-cols-[1fr_1fr_auto] md:items-end">
          <label className="block text-sm font-medium text-slate-600">
            Từ tháng
            <input
              type="month"
              max={draftRange.toMonth || currentMonth}
              value={draftRange.fromMonth}
              onChange={(event) => updateDraft('fromMonth', event.target.value)}
              className="mt-2 h-11 w-full rounded-xl border border-slate-200 bg-white px-3 text-sm outline-none focus:border-emerald-500 focus:ring-4 focus:ring-emerald-50"
            />
          </label>
          <label className="block text-sm font-medium text-slate-600">
            Đến tháng
            <input
              type="month"
              min={draftRange.fromMonth}
              max={currentMonth}
              value={draftRange.toMonth}
              onChange={(event) => updateDraft('toMonth', event.target.value)}
              className="mt-2 h-11 w-full rounded-xl border border-slate-200 bg-white px-3 text-sm outline-none focus:border-emerald-500 focus:ring-4 focus:ring-emerald-50"
            />
          </label>
          <div className="flex gap-2">
            <button type="submit" className="admin-primary-btn">
              <CalendarDays size={16} />
              Áp dụng
            </button>
            <button type="button" onClick={resetRange} className="admin-secondary-btn" aria-label="Đặt lại khoảng tháng">
              <RotateCcw size={16} />
              Đặt lại
            </button>
          </div>
        </div>
        {filterError && <p role="alert" className="mt-3 text-sm text-red-600">{filterError}</p>}
        <p className="mt-3 text-xs text-slate-500">Chọn tối đa 36 tháng. Báo cáo mặc định hiển thị 12 tháng gần nhất.</p>
      </form>

      {query.isError && (
        <div role="alert" className="rounded-xl border border-red-100 bg-red-50 p-4 text-sm text-red-700">
          {query.data ? 'Chưa thể cập nhật số liệu mới; đang giữ dữ liệu đã tải.' : query.errorMessage}
          <button type="button" onClick={() => query.refetch()} className="ml-3 font-semibold underline">Thử lại</button>
        </div>
      )}

      {query.isLoading ? (
        <div role="status" className="rounded-2xl border border-slate-200 bg-white p-10 text-center">
          <FrogLoading label="Đang tải thống kê tài chính..." />
        </div>
      ) : query.data && (
        <>
          <div className="admin-stats">
            <SummaryCard
              icon={BadgeDollarSign}
              tone="blue"
              label="Doanh thu hóa đơn trong kỳ"
              value={formatVnd(totalRevenue)}
              note="Chỉ tính hóa đơn đã phát hành, không gồm hóa đơn đã hủy"
            />
            <SummaryCard
              icon={Crown}
              tone="purple"
              label="Doanh thu từ VIP"
              value={formatVnd(vipRevenue)}
              note={`${months.reduce((total, item) => total + item.vipInvoiceCount, 0)} hóa đơn VIP trong kỳ`}
            />
            <SummaryCard
              icon={ReceiptText}
              tone="orange"
              label="Doanh thu nạp Point"
              value={formatVnd(pointsRevenue)}
              note={`${months.reduce((total, item) => total + item.pointsInvoiceCount, 0)} hóa đơn Point trong kỳ`}
            />
            <SummaryCard
              icon={UsersRound}
              tone="blue"
              label="Tài khoản đang có VIP"
              value={new Intl.NumberFormat('vi-VN').format(query.data.activeVipAccounts)}
              note="Tính các gói VIP còn hiệu lực hiện tại"
            />
          </div>

          <section className="admin-panel">
            <div className="admin-panel__heading">
              <div>
                <h3>Doanh thu theo tháng</h3>
                <p>So sánh tiền thu từ gói VIP và nạp Point trong khoảng đã chọn.</p>
              </div>
              <span className="admin-result-count">{formatVnd(totalRevenue)} trong kỳ</span>
            </div>

            {months.length ? (
              <div className="border-t border-emerald-100 px-5 py-6 sm:px-7">
                <div className="mb-5 flex flex-wrap gap-x-5 gap-y-2 text-xs text-slate-600" aria-label="Chú giải biểu đồ">
                  <span className="inline-flex items-center gap-2"><i className="h-2.5 w-2.5 rounded-sm bg-emerald-500" />VIP</span>
                  <span className="inline-flex items-center gap-2"><i className="h-2.5 w-2.5 rounded-sm bg-sky-500" />Nạp Point</span>
                </div>
                {maxMonthlyRevenue === 0 ? (
                  <p className="py-12 text-center text-sm text-slate-500">Chưa có hóa đơn đã thanh toán trong khoảng tháng này.</p>
                ) : (
                  <div className="overflow-x-auto pb-2">
                    <div className="flex min-w-max items-end gap-3">
                      {months.map((item) => {
                        const monthRevenue = item.vipRevenueVnd + item.pointsRevenueVnd
                        const barHeight = monthRevenue ? Math.max(4, monthRevenue / maxMonthlyRevenue * 180) : 0
                        const vipHeight = monthRevenue ? item.vipRevenueVnd / monthRevenue * 100 : 0
                        const pointsHeight = monthRevenue ? item.pointsRevenueVnd / monthRevenue * 100 : 0
                        return (
                          <div key={item.month} className="flex w-[76px] shrink-0 flex-col items-center">
                            <span className="mb-2 text-[10px] font-semibold text-slate-600">{monthRevenue ? formatVnd(monthRevenue) : '—'}</span>
                            <div
                              className="flex w-9 flex-col justify-end overflow-hidden rounded-t-md bg-slate-100"
                              style={{ height: `${barHeight}px` }}
                              title={`${formatMonthLabel(item.month)}: VIP ${formatVnd(item.vipRevenueVnd)}, nạp Point ${formatVnd(item.pointsRevenueVnd)}`}
                              aria-label={`${formatMonthLabel(item.month)}: VIP ${formatVnd(item.vipRevenueVnd)}, nạp Point ${formatVnd(item.pointsRevenueVnd)}`}
                            >
                              {item.vipRevenueVnd > 0 && <span className="block w-full bg-emerald-500" style={{ height: `${vipHeight}%` }} />}
                              {item.pointsRevenueVnd > 0 && <span className="block w-full bg-sky-500" style={{ height: `${pointsHeight}%` }} />}
                            </div>
                            <span className="mt-3 text-[10px] text-slate-500">{item.month.slice(5)}/{item.month.slice(2, 4)}</span>
                          </div>
                        )
                      })}
                    </div>
                  </div>
                )}
              </div>
            ) : (
              <div className="admin-dashboard-empty border-t border-emerald-100">
                <ChartColumnIncreasing size={28} className="mb-3 text-emerald-700" />
                <h3>Chưa có dữ liệu theo tháng</h3>
                <p>Thử chọn một khoảng thời gian khác.</p>
              </div>
            )}
          </section>

          <section className="admin-panel">
            <div className="admin-panel__heading">
              <div>
                <h3>Chi tiết từng tháng</h3>
                <p>Số tài khoản mua VIP là số tài khoản riêng biệt trong từng tháng.</p>
              </div>
            </div>
            <div className="admin-table-wrap">
              <table className="admin-table min-w-[900px]">
                <thead>
                  <tr>
                    <th>Tháng</th>
                    <th>Tài khoản mua VIP</th>
                    <th>Hóa đơn VIP</th>
                    <th>Doanh thu VIP</th>
                    <th>Hóa đơn Point</th>
                    <th>Doanh thu Point</th>
                    <th>Tổng doanh thu</th>
                  </tr>
                </thead>
                <tbody>
                  {months.map((item) => (
                    <tr key={item.month}>
                      <td><strong>{formatMonthLabel(item.month)}</strong></td>
                      <td>{new Intl.NumberFormat('vi-VN').format(item.vipBuyerCount)}</td>
                      <td>{new Intl.NumberFormat('vi-VN').format(item.vipInvoiceCount)}</td>
                      <td>{formatVnd(item.vipRevenueVnd)}</td>
                      <td>{new Intl.NumberFormat('vi-VN').format(item.pointsInvoiceCount)}</td>
                      <td>{formatVnd(item.pointsRevenueVnd)}</td>
                      <td className="font-semibold">{formatVnd(item.vipRevenueVnd + item.pointsRevenueVnd)}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </section>

          <p className="text-xs leading-5 text-slate-500">
            Doanh thu chỉ cộng hóa đơn trạng thái ISSUED; hóa đơn VOID không được tính. VIP đổi bằng Point không ghi nhận thêm doanh thu vì tiền đã được ghi nhận khi nạp Point. Point trong ví là số dư sử dụng trong hệ thống, không phải tiền mặt; giá trị quy đổi tham khảo theo mức 5.000 VND/Point.
          </p>
        </>
      )}
    </div>
  )
}
