package com.example.tp3_scurit.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tp3_scurit.R
import com.example.tp3_scurit.adapter.PostAdapter
import com.example.tp3_scurit.model.Post
import com.example.tp3_scurit.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PostsFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var postAdapter: PostAdapter
    private val postsList = mutableListOf<Post>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_posts, container, false)
        recyclerView = view.findViewById(R.id.recyclerViewPosts)
        progressBar = view.findViewById(R.id.progressBarPosts)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        postAdapter = PostAdapter(postsList) { post ->
            deletePost(post)
        }
        recyclerView.adapter = postAdapter

        fetchPosts()

        return view
    }

    private fun fetchPosts() {
        progressBar.visibility = View.VISIBLE
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val posts = RetrofitClient.apiService.getPosts()
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    postsList.clear()
                    postsList.addAll(posts)
                    postAdapter.notifyDataSetChanged()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    Toast.makeText(requireContext(), "Erreur lors du chargement des articles: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun deletePost(post: Post) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitClient.apiService.deletePost(post.id)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful || response.code() == 200 || response.code() == 204) {
                        val index = postsList.indexOf(post)
                        if (index != -1) {
                            postsList.removeAt(index)
                            postAdapter.notifyItemRemoved(index)
                        }
                        Toast.makeText(requireContext(), "Article ${post.id} supprimé avec succès", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(requireContext(), "Échec de la suppression: ${response.code()}", Toast.LENGTH_LONG).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Erreur réseau: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
