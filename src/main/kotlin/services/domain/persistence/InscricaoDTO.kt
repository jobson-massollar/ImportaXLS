package services.domain.persistence

import model.EntityDTO
import model.Inscricao
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlin.uuid.Uuid

class InscricaoDTO(id: Uuid?, val matricula: String, val nomeAluno: String, val codigo: String, val nome:String, val turma: String, val prioridade: Int, val situacao: Int, val descricao: String, val ano: Int, val periodo: Int, val dataSolicitacao: LocalDate, val horaSolicitacao: LocalTime, val dataProcessamento: LocalDate?): EntityDTO(id) {

    companion object {
        fun fromEntity(i: Inscricao) = InscricaoDTO(i.id, i.matricula, i.nomeAluno, i.codigo, i.nome, i.turma, i.prioridade, i.situacao, i.descricao, i.ano, i.periodo, i.dataSolicitacao, i.horaSolicitacao, i.dataProcessamento)
    }
}