package com.vijayi.vidyakulxml.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vijayi.vidyakulxml.R
import com.vijayi.vidyakulxml.models.Users
import com.vijayi.vidyakulxml.sealed.MainItem
import com.vijayi.vidyakulxml.ui.UsersScreen
import androidx.annotation.Px

class MainAdapter(
    private val onUserClick: (Users) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_A = 0
        const val TYPE_B = 1
    }

    private val items = mutableListOf<MainItem>()

    fun setItems(newItems: List<MainItem>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged() // can be improved with DiffUtil if needed
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is MainItem.TypeA -> TYPE_A
            is MainItem.TypeB -> TYPE_B
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder =
        when (viewType) {
            TYPE_A -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_recycler, parent, false)
                TypeAViewHolder(view, onUserClick)
            }
            TYPE_B -> {
                val composeView = ComposeView(parent.context)
                composeView.layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                TypeBViewHolder(composeView)
            }
            else -> throw IllegalArgumentException("Unknown view type")
        }




    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is MainItem.TypeA -> (holder as TypeAViewHolder).bind(item.users)
            is MainItem.TypeB -> (holder as TypeBViewHolder).bind(item.users)
        }
    }

    override fun getItemCount(): Int = items.size

    class TypeAViewHolder(itemView: View, val onUserClick: (Users) -> Unit) :
        RecyclerView.ViewHolder(itemView) {

        private val recyclerView: RecyclerView = itemView.findViewById(R.id.nested_recycler)
        private val adapter = UsersAdapter(onUserClick)

        init {
            recyclerView.layoutManager = LinearLayoutManager(itemView.context)
            recyclerView.adapter = adapter
        }

        fun bind(users: List<Users>) {
            adapter.submitList(users)
        }
    }

    class TypeBViewHolder(val composeView: ComposeView) : RecyclerView.ViewHolder(composeView) {
//        fun bind(users: List<Users>) {
//            composeView.setContent {
//                UsersScreen(usersResult = Result.success(users))
//            }
//        }

        fun bind(users: List<Users>) {
            // Give ComposeView a reasonable fixed height
            val heightPx = (600 * composeView.context.resources.displayMetrics.density).toInt()
            composeView.layoutParams = RecyclerView.LayoutParams(
                RecyclerView.LayoutParams.MATCH_PARENT,
                heightPx
            )
            composeView.setContent {
                UsersScreen(usersResult = Result.success(users))
            }
        }
    }


    // Helper extension to convert dp to px
    fun Int.dpToPx(context: Context): Int =
        (this * context.resources.displayMetrics.density).toInt()
}
