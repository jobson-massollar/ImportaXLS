package model

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

class Inscricao(val matricula: String, val nomeAluno: String, val codigo: String, val nome: String, val turma: String, val prioridade: Int, val situacao: Int, val descricao: String, val ano: Int, val periodo: Int, val dataSolicitacao: LocalDate, val horaSolicitacao: LocalTime, val dataProcessamento: LocalDate?):
    Entity() {

    companion object {
        fun of(
            matricula: String,
            nomeAluno: String,
            codigo: String,
            nome: String,
            turma: String,
            prioridade: Int,
            situacao: Int,
            descricao: String,
            ano: Int,
            periodo: Int,
            dataSolicitacao: LocalDate,
            horaSolicitacao: LocalTime,
            dataProcessamento: LocalDate?
        ) =
            Inscricao(matricula, nomeAluno, codigo, nome, turma, prioridade, situacao, descricao, ano, periodo, dataSolicitacao, horaSolicitacao, dataProcessamento)
    }
}