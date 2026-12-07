
package com.salmanplus.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "questions")
data class QuestionEntity(

    @PrimaryKey
    val questionId: String,

    val subject: String,
    val chapter: String,
    val questionText: String,

    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,

    val correctAnswer: String,
    val explanation: String,

    val difficulty: String,
    val questionType: String = "MCQ"
)
