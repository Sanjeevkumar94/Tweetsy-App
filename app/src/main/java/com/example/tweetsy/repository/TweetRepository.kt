package com.example.tweetsy.repository

import com.example.tweetsy.api.TweetsyApi
import com.example.tweetsy.models.TweetListItem
import com.example.tweetsy.utils.NetworkUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class TweetRepository @Inject constructor(
    private val tweetsyApi: TweetsyApi,
    private val networkUtils: NetworkUtils
) {

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>>
        get() = _categories

    private val _tweets = MutableStateFlow<List<TweetListItem>>(emptyList())
    val tweets: StateFlow<List<TweetListItem>>
        get() = _tweets


    suspend fun getCategories() {

        val response = tweetsyApi.getCategories()

        if (response.isSuccessful && response.body() != null) {
            _categories.emit(response.body()!!)
        }
    }

    suspend fun getTweets(category: String) {
        val result = tweetsyApi.getTweets("tweets[?(@.category==\"$category\")]")

        if (result.isSuccessful && result.body() != null) {
            _tweets.emit(result.body()!!)
        }
    }


}