package com.example.favorites.ui.adapter.adapter


import androidx.recyclerview.widget.DiffUtil
import com.example.common.models.Course
import com.example.ui.courseAdapterDelegate
import com.hannesdorfmann.adapterdelegates4.AsyncListDifferDelegationAdapter

class CourseAdapter(
    onLikeClick: (Course) -> Unit,
    onDetailsClick: (Course) -> Unit
) : AsyncListDifferDelegationAdapter<Course>(CourseDiffCallback()) {

    init {
        delegatesManager.addDelegate(courseAdapterDelegate(onLikeClick, onDetailsClick))
    }

    class CourseDiffCallback : DiffUtil.ItemCallback<Course>() {
        override fun areItemsTheSame(oldItem: Course, newItem: Course): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Course, newItem: Course): Boolean =
            oldItem == newItem
    }
}
