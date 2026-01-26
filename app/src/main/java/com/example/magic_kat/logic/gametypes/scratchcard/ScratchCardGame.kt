import com.example.magic_kat.logic.domain.Player
import com.example.magic_kat.logic.game.Bet
import com.example.magic_kat.logic.game.GameType
import com.example.magic_kat.logic.game.IGame
import com.example.magic_kat.logic.gametypes.scratchcard.Field
import com.example.magic_kat.logic.gametypes.scratchcard.ScratchCard

class ScratchCardGame : IGame {

    override val name = GameType.SCRATCHCARD
    override val minPlayers = 1
    override val maxPlayers = 1
    override val supportedBets = listOf(1f, 5f, 10f, 20f)
    override val bets = mutableMapOf<Player, Bet>()
    var lastWin: MutableMap<Player, Float> = mutableMapOf()

    private lateinit var scratchCard: ScratchCard

    override fun startGame() {
        scratchCard = ScratchCard.standard3x3()
    }

    override fun endGame(): Map<Player, Float> {
        scratchCard.revealAllFields()

        val reward = scratchCard.calculateReward()
        val (player, bet) = bets.entries.first()
        bets.clear()
        lastWin = mapOf(player to reward * bet.amount) as MutableMap<Player, Float>
        return mapOf(player to reward * bet.amount)
    }

    override fun placeBet(player: Player, bet: Bet) {
        bets[player] = bet
    }

    fun scratchField(index: Int) {
        scratchCard.scratchField(index)
    }
    fun revealAllFields(){
        scratchCard.revealAllFields()
    }
    fun getFields(): List<Field> = scratchCard.getFields()

}
