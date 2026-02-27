fun contaAlunosAprovados(lista: List<Aluno>): Int {
    return lista.filter { it.estaAprovado() }.count()
}
fun contaAlunosPortuguesesAprovados(lista: List<Aluno>): Int {
    return contaAlunosAprovados(lista.filter{it.getNacionalidade() == "Portuguesa"})
}
fun getNomesDosAlunosAprovados(lista: List<Aluno>): String {
    return lista.filter{it.estaAprovado()}.joinToString(","){it.getNome()}
}
fun quantasNotasDiferentes(lista: List<Aluno>): Int {
    return lista.map { it.getNota() }.distinct().count()
}
fun mediaNotasEstrangeiras(lista: List<Aluno>): Double {
    val soma = lista.filter{ it.getNacionalidade() != "Portuguesa"}.count()
    val nalunos : Double = lista.filter{it.getNacionalidade() != "Portuguesa"}.map{it.getNota().toDouble()}.sum()
    return (nalunos/soma)
}
fun nomeDos2AlunosComNotaMaisAltaOrdenadasDecrescente(lista: List<Aluno>): List<String> {
    return lista.sortedWith{ i1, i2 -> i1.getNota()- i2.getNota() }.reversed().take(2).map{it.getNome()}
}
fun dadosDos3AlunosComNotaMaisAltaOrdenadosCrescente(lista: List<Aluno>): List<String> {
    return lista.sortedWith{ i1, i2 -> i1.getNota()- i2.getNota()}.reversed().take(3).reversed().map{it.toString()}
}
fun main() {
}
