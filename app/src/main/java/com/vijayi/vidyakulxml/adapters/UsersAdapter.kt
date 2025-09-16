package com.vijayi.vidyakulxml.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.vijayi.vidyakulxml.R
import com.vijayi.vidyakulxml.models.Users

class UsersAdapter(
    private val onItemClick: (Users) -> Unit
) : ListAdapter<Users, UsersAdapter.UserViewHolder>(DiffCallback()) {

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvName)
        private val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        private val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)
        private val tvPhone: TextView = itemView.findViewById(R.id.tvPhone)

        fun bind(user: Users) {
            tvName.text = user.name ?: "Unknown name"
            tvUsername.text = user.username ?: "Unknown username"
            tvEmail.text = user.email ?: "Unknown email"
            tvPhone.text = user.phone ?: "Unknown phone"

            itemView.setOnClickListener { onItemClick(user) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_users, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Users>() {
        override fun areItemsTheSame(oldItem: Users, newItem: Users): Boolean =
            oldItem.id == newItem.id // Assuming Users has a unique 'id'

        override fun areContentsTheSame(oldItem: Users, newItem: Users): Boolean =
            oldItem == newItem
    }
}

