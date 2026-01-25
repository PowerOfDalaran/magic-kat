package com.example.magic_kat.logic.gameroom

import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.IGame

object GameManager {
    private val activeRooms = mutableMapOf<Int, GameRoom>()
    var id: Int = 0
    fun getRoom(roomId: Int): GameRoom? = activeRooms.get(roomId)
    fun getRooms(): List<GameRoom> =
        activeRooms.toSortedMap().values.toList()

    fun findOrCreateRoom(
        game: IGame,
        player: Player,
        playerLimit: Int
    ): GameRoom {

        val room: GameRoom = (activeRooms.values.firstOrNull {
            it.game::class == game::class &&
                    it.players.size < it.maxPlayers &&
                    !it.isActive
        } ?: createRoom(game, playerLimit)) as GameRoom

        room.addPlayer(player)
        return room
    }
    fun createRoom(game: IGame, playerLimit: Int) {
        activeRooms[id++] = GameRoom(game,playerLimit)
    }
    fun closeRoom(roomId: Int){
        activeRooms.remove(roomId)
    }
}