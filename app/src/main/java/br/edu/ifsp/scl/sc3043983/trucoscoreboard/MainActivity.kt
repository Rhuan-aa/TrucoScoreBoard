package br.edu.ifsp.scl.sc3043983.trucoscoreboard

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.sc3043983.trucoscoreboard.databinding.ActivityMainBinding
import kotlin.getValue

class MainActivity : AppCompatActivity() {
    private val binding : ActivityMainBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }
    private val teamA = TrucoTeam("Equipe A")
    private val teamB = TrucoTeam("Equipe B")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setupListeners()
        updateUI()
    }

    private fun setupListeners() {
        binding.btnMaisUmA.setOnClickListener { processPoint(teamA, 1) }
        binding.btnMaisTresA.setOnClickListener { processPoint(teamA, 3) }

        binding.btnMaisUmB.setOnClickListener { processPoint(teamB, 1) }
        binding.btnMaisTresB.setOnClickListener { processPoint(teamB, 3) }

        binding.btnReiniciar.setOnClickListener {
            teamA.reset()
            teamB.reset()
            updateUI()
            setButtonsEnabled(true)
        }
    }

    private fun processPoint(team: TrucoTeam, value: Int) {
        if (teamA.isWinner() || teamB.isWinner()) {
            Toast.makeText(
                this,
                "O jogo acabou! Reinicie para jogar novamente.",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        team.addPoints(value)
        updateUI()

        when {
            team.isWinner() -> {
                Toast.makeText(
                    this,
                    "${team.name} venceu!",
                    Toast.LENGTH_SHORT
                ).show()
                setButtonsEnabled(false)
            }
            team.isHandOfEleven() -> {
                Toast.makeText(
                    this,
                    "${team.name} entrou na Mão de 11!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun setButtonsEnabled(enabled: Boolean) {
        binding.btnMaisUmA.isEnabled = enabled
        binding.btnMaisTresA.isEnabled = enabled
        binding.btnMaisUmB.isEnabled = enabled
        binding.btnMaisTresB.isEnabled = enabled
    }

    private fun updateUI() {
        binding.tvPontosA.text = teamA.score.toString()
        binding.tvPontosB.text = teamB.score.toString()
    }
}