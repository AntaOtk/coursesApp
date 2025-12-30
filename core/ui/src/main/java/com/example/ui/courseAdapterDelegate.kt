package com.example.ui

import com.example.common.model.Course
import com.example.ui.databinding.ItemCourseBinding
import com.example.ui.databinding.ItemCourseBinding.bind
import java.time.format.DateTimeFormatter
import java.util.Locale

fun courseAdapterDelegate(
    onLikeClick: (Course) -> Unit,
    onDetailsClick: (Course) -> Unit
) = adapterDelegateViewBinding<Course, Any, ItemCourseBinding>(
    { layoutInflater, root -> ItemCourseBinding.inflate(layoutInflater, root, false) }
) {
    val dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))

    bind {
        with(binding) {
            courseTitle.text = item.title
            courseDescription.text = item.text
            priceText.text = "${item.price} ₽"
            ratingBadge.text = "★ ${item.rate}"
            dateBadge.text = item.startDate.format(dateFormatter)

            val bookmarkRes = if (item.hasLike) {
                R.drawable.ic_bookmark_filled
            } else {
                R.drawable.ic_bookmark
            }
            bookmarkIcon.setImageResource(bookmarkRes)
            bookmarkIcon.setOnClickListener { onLikeClick(item) }
            detailsLink.setOnClickListener { onDetailsClick(item) }
            root.setOnClickListener { onDetailsClick(item) }
        }
    }
}
