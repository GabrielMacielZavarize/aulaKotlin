fun main() {
     // 1. Definição da lista de requisitos
     val listaDeRegras = listOf(
         Requisito("Mínimo de 5 caracteres") { it.length >= 5 },
         Requisito("Deve conter o nome do maior artilheiro da Seleção Brasileira (Neymar)") { it.contains("Neymar") },
         // O any irá percorrer cada letra da senha para ver se cumpriu o requisito
         Requisito("Deve conter pelo menos uma letra maiúscula") { it.any {a->a.isUpperCase()}},
         Requisito("Deve conter ao menos 1 número") {it.any {a->a.isDigit()}},
         Requisito("Deve conter a palavra 'kotlin'") { it.lowercase().contains("kotlin") },
         Requisito("Deve conter um caractere especial (!@#\$%)") { it.any { c -> "!@#\$%^&*".contains(c) } },
         Requisito("Deve conter pelo menos um emoji 🎯") { it.any { c -> c.code > 127 } },
         Requisito("Deve conter menos de 25 caracteres") { it.length <= 25},
         Requisito("A senha deve conter o segundo atual como número")  {
             a->val segundoAtual = java.time.LocalTime.now().second
             a.contains(segundoAtual.toString())
         }
         )

     var senhaAprovada = false

     // 2. Loop de tentativa e erro
     do {
         println("\nDigite sua senha:")
         val entrada = readLine() ?: "" // Null Safety com operador Elvis

         var erroEncontrado: String? = null

         for (regra in listaDeRegras) {
             if (!regra.validacao(entrada)) {
                 erroEncontrado = regra.mensagemErro
                 break
                 }
             }

         if (erroEncontrado != null) {
             println("❌ ERRO: $erroEncontrado")
             } else {
             println("✅ SUCESSO! Senha aceite pelo Overlord.")
             senhaAprovada = true
            }
    } while (!senhaAprovada)
}

data class Requisito(
    var  mensagemErro: String,
    // Aqui iremos aplicar Lambda. (Vamos receber uma String e retornar Boolean)
    val validacao: (String) -> Boolean
)