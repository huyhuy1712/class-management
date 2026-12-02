export const statusLabels = {
  ACTIVE: 'Hoạt động',
  PENDING: 'Chờ duyệt',
  BANNED: 'Đã khóa',
}

export function editUserForm(user) {
  return {
    fullName: user.fullName,
    username: user.username,
    email: user.email,
    phone: user.phone ?? '',
    role: user.role,
    status: user.status,
    password: '',
  }
}

export function getRoleLabel(role) {
  if (role === 'STUDENT') return 'Học sinh'
  if (role === 'TEACHER') return 'Giáo viên'
  return role
}

export function filterUsers(users, keyword, roleFilter, statusFilter, vipFilter = 'ALL') {
  const normalizedKeyword = keyword.trim().toLowerCase()

  return users.filter((user) => {
    const matchesKeyword = [user.name, user.username, user.email]
      .some((value) => String(value ?? '').toLowerCase().includes(normalizedKeyword))
    const matchesRole = roleFilter === 'ALL' || user.role === roleFilter
    const matchesStatus = statusFilter === 'ALL' || user.status === statusFilter
    const hasVip = user.role === 'TEACHER' && Boolean(user.vipTier)
    const matchesVip = vipFilter === 'ALL'
      || (vipFilter === 'VIP' && hasVip)
      || (vipFilter === 'NO_VIP' && user.role === 'TEACHER' && !hasVip)

    return matchesKeyword && matchesRole && matchesStatus && matchesVip
  })
}
