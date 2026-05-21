package sistemaLogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
	
	Usuario findByEmail(String email);

}
