package Aula4;

public class ObjetoFornecedor {

	public static void main(String[] args) {
		
		Fornecedor fornecedor = new Fornecedor();
		
		fornecedor.setTelefone("(11) 99456-7892");
		fornecedor.setRazaoSocial("Arcos Dourados Comércio de Alimentos Ltda");
		fornecedor.setNomeFantasia("McDonald's");
		fornecedor.setInscricaoEstadual("0000000001");
		fornecedor.setId(455434);
		fornecedor.setEndereco("Virgilio de Rezende");
		fornecedor.setEmail("mclindo@gmail.com.br");
		fornecedor.setCnpj("3434434343-09");
		
		System.out.println();
		System.out.println(fornecedor.getTelefone());
		System.out.println(fornecedor.getRazaoSocial());
		System.out.println(fornecedor.getNomeFantasia());
		System.out.println(fornecedor.getInscricaoEstadual());
		System.out.println(fornecedor.getId());
		System.out.println(fornecedor.getEndereco());
		System.out.println(fornecedor.getEmail());
		System.out.println(fornecedor.getCnpj());

	}

}
