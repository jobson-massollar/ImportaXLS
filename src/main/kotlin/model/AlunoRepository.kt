package model

import services.domain.persistence.AlunoDTO
import services.domain.persistence.DAOFactory
import services.domain.persistence.IDAO.IAlunoDAO

class AlunoRepository: Repository<Aluno, IAlunoDAO, AlunoDTO>() {

    override val dao: IAlunoDAO = DAOFactory.getDAO(DAOFactory.Type.ALUNO)

    override fun createDTO(e: Aluno) = AlunoDTO.fromEntity(e)

    override fun createEntity(dto: AlunoDTO) = Aluno.of(dto.matricula, dto.nome, dto.sexo, dto.dataNasc, dto.cpf, dto.versao, dto.ingresso, dto.evasao, dto.dataEvasao, dto.logradouro, dto.numero, dto.complemento, dto.bairro, dto.cidade, dto.cep, dto.telefone1, dto.telefone2, dto.email)

    fun updateAluno(data: DadosAluno) {
        dao.updateAddress(data)
    }
}