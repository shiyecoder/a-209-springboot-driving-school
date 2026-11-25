/**
 * 日期格式化工具函数
 */

/**
 * 格式化日期为 YYYY-MM-DD
 * @param {string|Date} date - 日期字符串或Date对象
 * @returns {string} 格式化后的日期字符串
 */
export function formatDate(date) {
  if (!date) return ''
  
  // 如果已经是字符串格式 YYYY-MM-DD，直接返回
  if (typeof date === 'string' && /^\d{4}-\d{2}-\d{2}$/.test(date)) {
    return date
  }
  
  // 如果是字符串格式 YYYY-MM-DD HH:mm:ss，只取日期部分
  if (typeof date === 'string' && /^\d{4}-\d{2}-\d{2}/.test(date)) {
    return date.split(' ')[0]
  }
  
  // 处理Date对象或需要解析的字符串
  let d
  if (date instanceof Date) {
    d = date
  } else {
    // 对于日期字符串，使用本地时间解析，避免时区问题
    const dateStr = String(date).trim()
    // 如果是 YYYY-MM-DD 格式，手动解析避免时区问题
    if (/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) {
      const [year, month, day] = dateStr.split('-')
      d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day))
    } else {
      d = new Date(dateStr)
    }
  }
  
  // 检查日期是否有效
  if (isNaN(d.getTime())) {
    return ''
  }
  
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  
  return `${year}-${month}-${day}`
}

/**
 * 格式化日期时间为 YYYY-MM-DD HH:mm
 * @param {string|Date} dateTime - 日期时间字符串或Date对象
 * @returns {string} 格式化后的日期时间字符串
 */
export function formatDateTime(dateTime) {
  if (!dateTime) return ''
  
  let d
  if (dateTime instanceof Date) {
    d = dateTime
  } else {
    const dateStr = String(dateTime).trim()
    // 如果是 YYYY-MM-DD 格式，只显示日期
    if (/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) {
      return dateStr
    }
    // 如果是 YYYY-MM-DD HH:mm:ss 格式，解析为本地时间
    if (/^\d{4}-\d{2}-\d{2}\s+\d{2}:\d{2}:\d{2}/.test(dateStr)) {
      const [datePart, timePart] = dateStr.split(' ')
      const [year, month, day] = datePart.split('-')
      const [hours, minutes] = timePart.split(':')
      d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day), parseInt(hours), parseInt(minutes))
    } else {
      d = new Date(dateStr)
    }
  }
  
  // 检查日期是否有效
  if (isNaN(d.getTime())) {
    return ''
  }
  
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const hours = String(d.getHours()).padStart(2, '0')
  const minutes = String(d.getMinutes()).padStart(2, '0')
  
  return `${year}-${month}-${day} ${hours}:${minutes}`
}

/**
 * 格式化日期时间为 YYYY-MM-DD HH:mm:ss
 * @param {string|Date} dateTime - 日期时间字符串或Date对象
 * @returns {string} 格式化后的日期时间字符串
 */
export function formatDateTimeFull(dateTime) {
  if (!dateTime) return ''
  
  let d
  if (dateTime instanceof Date) {
    d = dateTime
  } else {
    const dateStr = String(dateTime).trim()
    if (/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) {
      return `${dateStr} 00:00:00`
    }
    if (/^\d{4}-\d{2}-\d{2}\s+\d{2}:\d{2}:\d{2}/.test(dateStr)) {
      const [datePart, timePart] = dateStr.split(' ')
      const [year, month, day] = datePart.split('-')
      const [hours, minutes, seconds] = timePart.split(':')
      d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day), parseInt(hours), parseInt(minutes), parseInt(seconds || 0))
    } else {
      d = new Date(dateStr)
    }
  }
  
  if (isNaN(d.getTime())) {
    return ''
  }
  
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const hours = String(d.getHours()).padStart(2, '0')
  const minutes = String(d.getMinutes()).padStart(2, '0')
  const seconds = String(d.getSeconds()).padStart(2, '0')
  
  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`
}

