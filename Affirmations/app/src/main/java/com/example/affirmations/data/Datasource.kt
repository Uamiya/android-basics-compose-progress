package com.example.affirmations.data

import com.example.affirmations.R
import com.example.affirmations.model.Affirmation

class Datasource {
    fun loadAffirmations(): List<Affirmation> {
        return listOf(
            Affirmation(R.string.affirmation1, R.drawable.mem2),
            Affirmation(R.string.affirmation2, R.drawable.mem3),
            Affirmation(R.string.affirmation3, R.drawable.image3)
        )
    }
}