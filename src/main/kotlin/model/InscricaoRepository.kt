package model

import services.domain.persistence.DAOFactory
import services.domain.persistence.IDAO.IInscricaoDAO
import services.domain.persistence.InscricaoDTO

class InscricaoRepository: Repository<Inscricao, IInscricaoDAO, InscricaoDTO>() {

    override val dao: IInscricaoDAO = DAOFactory.getDAO(DAOFactory.Type.INSCRICAO)

    override fun createDTO(e: Inscricao) = InscricaoDTO.fromEntity(e)

    override fun createEntity(dto: InscricaoDTO) = Inscricao.of(
        dto.matricula,
        dto.nomeAluno,
        dto.codigo,
        dto.nome,
        dto.turma,
        dto.prioridade,
        dto.situacao,
        dto.descricao,
        dto.ano,
        dto.periodo,
        dto.dataSolicitacao,
        dto.horaSolicitacao,
        dto.dataProcessamento
    )
}