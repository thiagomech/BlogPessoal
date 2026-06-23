package SENAI.ipiranga.com.blogPessoal.Security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import SENAI.ipiranga.com.blogPessoal.Model.Usuario;
import SENAI.ipiranga.com.blogPessoal.Repository.UsuarioRepository;

@Service
public class UserDetailsServicelmpl implements UserDetailsService {
	@Autowired
	private UsuarioRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Optional<Usuario> user =  userRepository.findByUsuario(username);
		user.orElseThrow(()-> new UsernameNotFoundException(username + " Not Found. "));
		return user.map(UserDetailsImpl::new).get();
		
	}
	
	
}
