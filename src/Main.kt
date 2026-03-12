fun main(){
    marketList()
}

fun marketList(){

    var leave : Boolean = true
    val stockList = mutableMapOf<String, Double>()


    do {
        println("--> Gerenciamento de Estoque <--")
        println(
            " 1 - Adicionar Produto \n 2 - Remover Produto \n 3 - Editar valor \n 4 - Itens no estoque \n 5 - Sair"
        )

        val op = readln()

        when(op){
            "1" -> {
                println("--> Adicionar produto <--")
                print("Nome: ")
                val nome = readln()
                println("--> Valor Do Produto <--")
                print("R$: ")
                val valor = readln().toDouble()
                stockList[nome] = valor //Insere novo item no nosso mapa. Se o nome já existia, ele sobrescreve o valor antigo.
            }


            "2" -> {
                do {
                    println("--> Remover produto <--")
                    println("Estoque atual: ${stockList.keys}")
                    println("0 = Cancelar/Sair")
                    print("Qual produto deseja remover?: ")
                    val nome = readln()

                    if (nome == "0") {
                        println("Operação cancelada")
                        break
                    }
                    if (stockList.containsKey(nome)) {
                        stockList.remove(nome)
                        println("Produto removido com sucesso!")
                    } else {
                        println("Informe corretamente o nome do produto")
                    }

                } while (!stockList.containsKey(nome) && stockList.isNotEmpty()) //se nao tiver mais itens ele sai do loop
            }


            "3" -> {
                if (stockList.isEmpty()) {
                    println("\n[!] O estoque está vazio.")
                } else {
                    var nome: String
                    do {
                        println("\n--> Editar valor <--")
                        println("Estoque atual: ${stockList.keys}")
                        println("0 = Cancelar/Sair")
                        print("Nome do produto que deseja editar: ")
                        nome = readln()
                        if (nome == "0") {
                            println("Operação cancelada")
                            break
                        }
                        if (stockList.containsKey(nome)) {
                            print("Novo valor para $nome: R$ ")
                            val valor = readln().toDoubleOrNull() ?: 0.0

                            stockList[nome] = valor
                            println("Valor atualizado com sucesso!")
                            break
                        } else {
                            println("Informe corretamente o nome do produto")
                        }

                    } while (!stockList.containsKey(nome))
                }
            }

            "4" -> {
                println("--> Itens no Sistema <--")
                stockList.forEach { nome, valor ->
                    println("Item: $nome R$ $valor")
                }
            }

            "5" -> {
                println("--> Você saiu do sistema <--")
                leave = false
            }
        }
    } while (leave)
}