package com.example.affirmationsapp.data

import com.example.affirmationsapp.model.Affirmation
import  com.example.affirmationsapp.R
/**
 * [Datasource] generates a list of [Affirmation]
 */
class Datasource {
    fun loadAffirmation():List<Affirmation>{
        return listOf<Affirmation>(
            Affirmation(R.string.affirmation1, R.drawable.image1),
            Affirmation(R.string.affirmation2, R.drawable.image2),
        )
    }

}