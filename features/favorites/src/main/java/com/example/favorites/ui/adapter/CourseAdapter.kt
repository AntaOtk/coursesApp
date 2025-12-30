package com.example.favorites.ui.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.common.models.Course
import com.example.core.ui.R
import com.example.core.ui.databinding.ItemCourseBinding
import java.time.format.DateTimeFormatter
import java.util.Locale


class CourseAdapter(
    private val onLikeClick: (Course) -> Unit,
    private val onDetailsClick: (Course) -> Unit
) : ListAdapter<Course, CourseAdapter.CourseViewHolder>(CourseDiffCallback()) {

    private val dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemCourseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CourseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CourseViewHolder(private val binding: ItemCourseBinding) :
        RecyclerView.ViewHolder(binding.root) {

        @SuppressLint("SetTextI18n")
        fun bind(course: Course) {
            with(binding) {
                courseTitle.text = course.title
                courseDescription.text = course.text
                priceText.text = "${course.price} ₽"
                ratingBadge.text = "★ ${course.rate}"
                dateBadge.text = course.startDate.format(dateFormatter)

                val bookmarkRes = if (course.hasLike) {
                    R.drawable.ic_bookmark_filled
                } else {
                    R.drawable.ic_bookmark
                }
                bookmarkIcon.setImageResource(bookmarkRes)

                bookmarkIcon.setOnClickListener { onLikeClick(course) }
                detailsLink.setOnClickListener { onDetailsClick(course) }
                root.setOnClickListener { onDetailsClick(course) }
            }
        }
    }

    class CourseDiffCallback : DiffUtil.ItemCallback<Course>() {
        override fun areItemsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem == newItem
        }
    }
}
