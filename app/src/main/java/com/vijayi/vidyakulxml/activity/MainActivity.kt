package com.vijayi.vidyakulxml.activity

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vijayi.vidyakulxml.R
import com.vijayi.vidyakulxml.adapters.MainAdapter
import com.vijayi.vidyakulxml.adapters.UsersAdapter
import com.vijayi.vidyakulxml.databinding.ActivityMainBinding
import com.vijayi.vidyakulxml.sealed.MainItem
import com.vijayi.vidyakulxml.viewmodels.UserViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: UserViewModel by viewModels()
    private lateinit var adapter: UsersAdapter
    private lateinit var mainAdapter: MainAdapter
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        mainAdapter = MainAdapter { user ->
            // Handle click
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = mainAdapter

        // Observe LiveData and set result here only
//        viewModel.usersResult.observe(this) { result ->
//            when {
//                result == null -> {
//                    binding.progressBar.visibility = View.VISIBLE
//                }
//                result.isFailure -> {
//                    binding.progressBar.visibility = View.GONE
//                    Toast.makeText(this, "Error loading users", Toast.LENGTH_SHORT).show()
//                }
//                else -> {
//                    binding.progressBar.visibility = View.GONE
//                    val users = result.getOrNull().orEmpty()
//                    adapter.submitList(users) // DiffUtil handles updates
//                }
//            }
//        }

        viewModel.usersResult.observe(this) { result ->
            when {
                result == null -> binding.progressBar.visibility = View.VISIBLE
                result.isFailure -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, "Error loading users", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    binding.progressBar.visibility = View.GONE
                    val users = result.getOrNull().orEmpty()

                    // Build list of items
                    val items = listOf(
                        MainItem.TypeA(users), // XML nested list
                        MainItem.TypeB(users)  // Compose list
                    )
                    mainAdapter.setItems(items)
                }
            }
        }

        viewModel.getUsers()
    }
}