class desafio_very_easy{}

    fun main() {

        println("Digite a operação (ex: 5 + 7): ")
        val entrada = readLine()

        if (entrada != null) {

            val partes = entrada.split(" ")

            if (partes.size == 3) {

                val num1 = partes[0].toDoubleOrNull()
                val operador = partes[1]
                val num2 = partes[2].toDoubleOrNull()

                if (num1 != null && num2 != null) {

                    val resultado = when (operador) {
                        "+" -> num1 + num2
                        "-" -> num1 - num2
                        "*" -> num1 * num2
                        "/" -> {
                            if (num2 != 0.0) num1 / num2
                            else "Erro: divisão por zero"
                        }
                        else -> "Operador inválido"
                    }

                    println("Resultado: $resultado")

                } else {
                    println("Erro: números inválidos")
                }

            } else {
                println("Formato inválido. Use: número operador número")
            }
        }
    }

