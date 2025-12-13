package com.example.tweetsy.models

data class TweetListItem(
    val category: String,
    val text: String
)




/*
postman request 'https://api.jsonbin.io/v3/b/69358077d0ea881f4018ab73?meta=false' \
--header 'X-JSON-Path: tweets[?(@.category=="android")]'*/
