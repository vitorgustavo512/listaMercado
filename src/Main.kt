//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val mercado = mutableListOf<String>()
    var opcao: Int

    do {
        println("\n--- MENU ---")
        println("1 - Adicionar item")
        println("2 - Remover item")
        println("3 - Listar itens")
        println("0 - Sair")
        print("Escolha: ")

        opcao = readln().toInt()

        when (opcao) {

            1 -> {
                print("Qual item deseja adicionar: ")
                val item = readln()
                mercado.add(item)
                println("item adicionado a lista")
            }

            2 -> {
                print("Qual item deseja remover: ")
                val item = readln()
                if (mercado.remove(item)) {
                    println("item removido")
                } else {
                    println("item não encontrado.")
                }
            }

            3 -> {
                println("\n--- LISTA ---")
                if (mercado.isEmpty()) {
                    println("Nenhuma item na lista")
                } else {
                    for ((i, t) in mercado.withIndex()) {
                        println("$i - $t")
                    }
                }
            }

            0 -> println("Saindo...")

            else -> println("Opção inválida!")
        }

    } while (opcao != 0)
}