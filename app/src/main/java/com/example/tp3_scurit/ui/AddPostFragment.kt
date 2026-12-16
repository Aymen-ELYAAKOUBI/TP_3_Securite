package com.example.tp3_scurit.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.tp3_scurit.R
import com.example.tp3_scurit.model.PostRequest
import com.example.tp3_scurit.network.RetrofitClient
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddPostFragment : Fragment() {

    private lateinit var etTitle: TextInputEditText
    private lateinit var etBody: TextInputEditText
    private lateinit var btnSend: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_post, container, false)
        etTitle = view.findViewById(R.id.etPostTitle)
        etBody = view.findViewById(R.id.etPostBody)
        btnSend = view.findViewById(R.id.btnSendPost)

        btnSend.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val body = etBody.text.toString().trim()

            if (title.isEmpty() || body.isEmpty()) {
                Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sendPost(title, body)
        }

        return view
    }

    private fun sendPost(title: String, body: String) {
        btnSend.isEnabled = false
        val postRequest = PostRequest(userId = 1, title = title, body = body)

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitClient.apiService.createPost(postRequest)
                withContext(Dispatchers.Main) {
                    btnSend.isEnabled = true
                    if (response.isSuccessful && response.body() != null) {
                        val created = response.body()!!
                        Toast.makeText(requireContext(), "Article créé avec succès! ID: ${created.id}", Toast.LENGTH_LONG).show()
                        etTitle.text?.clear()
                        etBody.text?.clear()
                    } else {
                        Toast.makeText(requireContext(), "Échec de l'envoi: ${response.code()}", Toast.LENGTH_LONG).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    btnSend.isEnabled = true
                    Toast.makeText(requireContext(), "Erreur réseau: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
