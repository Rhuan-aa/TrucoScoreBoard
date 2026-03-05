package br.edu.ifsp.scl.sc3043983.trucoscoreboard

class TrucoTeam(val name: String) {
    var score: Int = 0
        private set

    fun addPoints(points: Int) {
        if (score < 12) {
            score += points
            if (score > 12) score = 12
        }
    }

    fun isHandOfEleven(): Boolean = score == 11
    fun isWinner(): Boolean = score >= 12
    fun reset() {
        score = 0
    }
}