package com.example.sustainforandroid

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okio.IOException
import org.json.JSONArray
import org.json.JSONObject

class MainActivity : AppCompatActivity() {
    private val client = OkHttpClient()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etQuestion = findViewById<EditText>(R.id.etQuestion)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val txtResponse = findViewById<TextView>(R.id.txtResponse)

        btnSubmit.setOnClickListener {
            val question = etQuestion.text.toString().trim()
            if (question.isEmpty()) {
                Toast.makeText(this, getString(R.string.empty_question), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, question, Toast.LENGTH_SHORT).show()
            getResponse(question) { response ->
                runOnUiThread {
                    if (!isFinishing && !isDestroyed) {
                        txtResponse.text = response
                    }
                }
            } //GOING TO NEED TO CHANGE THIS WHEN YOU IMPLEMENT SUSTAIN BACKEND
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // Cancel in-flight requests so callbacks don't outlive the activity
        client.dispatcher.cancelAll()
    }

    fun getResponse(question: String, callback: (String) -> Unit) {
        val apiKey = "YOUR_API_KEY"
        val url = "https://api.openai.com/v1/completions"

        // Build the body with JSONObject so user input is properly escaped
        val requestBody = JSONObject()
            .put("prompt", question)
            .put("max_tokens", 500)
            .put("temperature", 0)
            .toString()

        val request = Request.Builder()
            .url(url)
            .addHeader("Content-Type", "application/json")
            .addHeader("Authorization", "Bearer $apiKey")
            .post(requestBody.toRequestBody("application/json".toMediaTypeOrNull()))
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("Error", "API failed", e)
                callback(getString(R.string.error_network))
            }

            override fun onResponse(call: Call, response: Response) {
                response.use {
                    val body = response.body?.string()
                    if (!response.isSuccessful || body == null) {
                        Log.e("Error", "API returned ${response.code}")
                        callback(getString(R.string.error_response))
                        return
                    }
                    Log.v("data", body)
                    try {
                        val jsonObject = JSONObject(body)
                        val jsonArray: JSONArray = jsonObject.getJSONArray("choices")
                        val textResult = jsonArray.getJSONObject(0).getString("text")
                        callback(textResult)
                    } catch (e: org.json.JSONException) {
                        Log.e("Error", "Failed to parse API response", e)
                        callback(getString(R.string.error_response))
                    }
                }
            }
        })
    }
}