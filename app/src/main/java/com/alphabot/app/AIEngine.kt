package com.alphabot.app

import android.content.Context

class AIEngine(private val context: Context) {
    private val dictionary = EgyptianCommandDictionary(context)

    fun processQuery(input: String): String {
        return dictionary.findAndExecuteCommand(input)
    }
}
