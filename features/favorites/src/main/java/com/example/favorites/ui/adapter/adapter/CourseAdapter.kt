package com.example.favorites.ui.adapter.adapter

import android.annotation.SuppressLint
import com.example.common.model.Course


import com.hannesdorfmann.adapterdelegates4.AsyncListDifferDelegationAdapter
import androidx.recyclerview.widget.DiffUtil
import com.example.ui.courseAdapterDelegate

class CourseAdapter(
    onLikeClick: (Course) -> Unit,
    onDetailsClick: (Course) -> Unit
) : AsyncListDifferDelegationAdapter<Any>(CourseDiffCallback()) {

    init {
        delegatesManager.addDelegate(courseAdapterDelegate(onLikeClick, onDetailsClick))
    }

    class CourseDiffCallback : DiffUtil.ItemCallback<Any>() {
        override fun areItemsTheSame(oldItem: Any, newItem: Any): Boolean {
            return if (oldItem is Course && newItem is Course) {
                oldItem.id == newItem.id
            } else {
                oldItem == newItem
            }
        }

        @SuppressLint("DiffUtilEquals")
        override fun areContentsTheSame(oldItem: Any, newItem: Any): Boolean {
            return oldItem == newItem
        }
    }
}
