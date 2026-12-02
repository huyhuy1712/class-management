import FrogLoading from '../../../../utils/FrogLoading'
import {
  ClipboardCheck,
  Copy,
  FileText,
  Pencil,
  Trash2,
} from 'lucide-react'

import { formatExamDateTime } from '../helpers/examHelpers'
import ExamEmptyState from './ExamEmptyState'
import ExamStatusBadge from './ExamStatusBadge'
import useRoutePrefetch from '../../../../query/useRoutePrefetch'
import { Tooltip } from 'antd'

function ExamTable({
  exams = [],
  onView,
  onEdit,
  onDelete,
  onPublish,
  onReassign,
  onCopy,
  copyingId = null,
  publishingId = null,
  
}) {
  const prefetch = useRoutePrefetch()
  if (!exams.length) {
    return (
      <div className="overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm">
        <ExamEmptyState />
      </div>
    )
  }

  return (
    <div className="overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm">
      <div className="overflow-x-auto">
        <table className="w-full min-w-[1050px]">
          <thead>
            <tr className="border-b border-slate-200 bg-slate-50/70">
              <th className="px-6 py-4 text-left text-xs font-semibold uppercase tracking-wide text-slate-500">
                Tên đề thi
              </th>

              <th className="px-5 py-4 text-left text-xs font-semibold uppercase tracking-wide text-slate-500">
                Giao cho lớp / học sinh
              </th>

              <th className="px-5 py-4 text-center text-xs font-semibold uppercase tracking-wide text-slate-500">
                Đã nộp
              </th>

              <th className="whitespace-nowrap px-5 py-4 text-left text-xs font-semibold uppercase tracking-wide text-slate-500">
                Trạng thái
              </th>

              <th className="px-5 py-4 text-left text-xs font-semibold uppercase tracking-wide text-slate-500">
                Thời gian tạo
              </th>

              <th className="px-6 py-4 text-right text-xs font-semibold uppercase tracking-wide text-slate-500">
                Hành động
              </th>
            </tr>
          </thead>

          <tbody className="divide-y divide-slate-100">
            {exams.map((exam) => {
              const assignedTo = exam.assignedTo?.length
                ? exam.assignedTo.join(', ')
                : 'Chưa giao'

              return (
                <tr
                  key={exam.id}
                  onClick={() => onView?.(exam)}
                  onMouseEnter={() => prefetch(`/teacher/exams/${exam.id}`)}
                  onFocus={() => prefetch(`/teacher/exams/${exam.id}`)}
                  className="cursor-pointer transition hover:bg-green-50/30"
                >
                  {/* TÊN ĐỀ */}
                  <td className="px-6 py-5">
                    <div className="flex items-center gap-3">
                      <div className="flex h-10 w-10 shrink-0 items-center justify-center rounded-xl bg-green-50 text-green-600">
                        <FileText size={20} />
                      </div>
                      <div className="min-w-0">
                        <Tooltip title={exam.title} placement="topLeft" trigger={['hover', 'focus']}>
                          <p
                            tabIndex={0}
                            className="block max-w-[330px] truncate text-sm font-semibold text-[#18301D] outline-none focus-visible:rounded focus-visible:ring-2 focus-visible:ring-emerald-400"
                          >
                            {exam.title}
                          </p>
                        </Tooltip>
                        <p className="mt-1 text-xs text-slate-400">
                          Mã đề: {exam.code || '---'}
                        </p>
                      </div>
                    </div>
                  </td>

                  {/* ĐỐI TƯỢNG ĐƯỢC GIAO */}
                  <td className="px-5 py-5">
                    <Tooltip title={assignedTo} placement="topLeft">
                      <span className="block max-w-[220px] truncate text-sm font-medium text-slate-600">
                        {assignedTo}
                      </span>
                    </Tooltip>
                  </td>

                  {/* SỐ BÀI ĐÃ NỘP */}
                  <td className="px-5 py-5 text-center">
                    <div className="inline-flex items-center gap-2 text-sm font-semibold text-slate-700">
                      <ClipboardCheck size={17} className="text-green-600" />
                      {exam.submittedCount ?? 0}
                    </div>
                  </td>

                  {/* STATUS */}
                  <td className="whitespace-nowrap px-5 py-5">
                    <ExamStatusBadge status={exam.status} />
                  </td>

                  {/* CREATED AT */}
                  <td className="px-5 py-5">
                    <span className="text-sm font-medium text-slate-600">
                      {formatExamDateTime(exam.createdAt)}
                    </span>
                  </td>

                  {/* ACTION */}
                  <td className="px-6 py-5">
                    <div className="flex items-center justify-end gap-1">
                      <Tooltip title="Sao chép thành bản nháp mới để sửa và giao lại">
                        <button
                          type="button"
                          aria-label={`Sao chép đề ${exam.title}`}
                          disabled={copyingId !== null}
                          onClick={(event) => {
                            event.stopPropagation()
                            onCopy?.(exam)
                          }}
                          className="inline-flex items-center gap-1 rounded-lg p-2 text-emerald-700 hover:bg-emerald-50 disabled:opacity-50"
                        >
                          <Copy size={18} />
                          {copyingId === exam.id && (
                            <span className="whitespace-nowrap text-xs">Đang sao chép…</span>
                          )}
                        </button>
                      </Tooltip>

                      {exam.status === 'PUBLISHED' && (
                        <button
                          type="button"
                          onClick={(event) => {
                            event.stopPropagation()
                            onReassign?.(exam)
                          }}
                          className="inline-flex h-7 items-center whitespace-nowrap rounded-md border border-emerald-200 bg-emerald-50 px-2 text-xs font-semibold text-emerald-700 hover:bg-emerald-100"
                        >
                          Giao lại
                        </button>
                      )}

                      {['DRAFT', 'PUBLISHED'].includes(exam.status) && (
                        <button
                          type="button"
                          disabled={publishingId !== null}
                          onClick={(event) => {
                            event.stopPropagation()
                            onPublish?.(exam)
                          }}
                          className="inline-flex h-7 items-center whitespace-nowrap rounded-md border border-green-200 bg-green-50 px-2 text-xs font-medium leading-none text-green-700 transition hover:bg-green-100 disabled:cursor-not-allowed disabled:opacity-50"
                        >
                          {publishingId === exam.id ? (
                            <FrogLoading compact label="Đang xử lý…" />
                          ) : exam.status === 'PUBLISHED' ? (
                            'Về nháp'
                          ) : (
                            'Xuất bản'
                          )}
                        </button>
                      )}

                      <button
                        type="button"
                        title="Chỉnh sửa"
                        onClick={(event) => {
                          event.stopPropagation()
                          onEdit?.(exam)
                        }}
                        className="rounded-lg p-2 text-slate-400 transition hover:bg-blue-50 hover:text-blue-600"
                      >
                        <Pencil size={18} />
                      </button>

                      <button
                        type="button"
                        title="Xóa đề thi"
                        onClick={(event) => {
                          event.stopPropagation()
                          onDelete?.(exam)
                        }}
                        className="rounded-lg p-2 text-slate-400 transition hover:bg-red-50 hover:text-red-500"
                      >
                        <Trash2 size={18} />
                      </button>
                    </div>
                  </td>
                </tr>
              )
            })}
          </tbody>
        </table>
      </div>
    </div>
  )
}

export default ExamTable
