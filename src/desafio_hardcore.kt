import javax.script.ScriptEngineManager
class desafio_hardcore {}

fun main() {

    println("Digite a expressão (mínimo 9 caracteres, com parênteses):")
    val entrada = readLine()

    if (entrada != null && entrada.length >= 9) {

        try {
            val engine = ScriptEngineManager().getEngineByName("JavaScript")
            val resultado = engine.eval(entrada)

            println("Resultado: $resultado")

        } catch (e: Exception) {
            println("Erro na expressão!")
        }

    } else {
        println("A expressão deve ter no mínimo 9 caracteres.")
    }
}


