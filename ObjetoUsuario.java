package Aula4;

public class ObjetoUsuario {

	public static void main(String[] args) {
		
		Usuario usuario1 = new Usuario();
		
		usuario1.setUsuario("@josefina_silva");
		usuario1.setSenha(110622);
		usuario1.setPermissao("concedida");
		usuario1.setNome("Josefina da Silva Santos");
		usuario1.setId(6712);
		
		System.out.println(usuario1.getId());
		System.out.println(usuario1.getNome());
		System.out.println(usuario1.getUsuario());
		System.out.println(usuario1.getSenha());
		System.out.println(usuario1.getPermissao());

	}

}
