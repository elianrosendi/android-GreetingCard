package com.example.greetingcard

class PlayerList {

    private val listOfPlayers : List<String> = listOf("Messi", "Cristiano Ronaldo", "Neymar", "Ronaldinho")

    fun getPlayer(): String {
        return listOfPlayers.random()
    }
}
