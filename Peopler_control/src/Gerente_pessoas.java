import java.util.List;
import java.util.ArrayList;

public class Gerente_pessoas {
	
	private List<Pessoa> Listapessoas;
	
	
	public Gerente_pessoas() {
		
		Listapessoas = new ArrayList<>();	
	}
	
	public List<Pessoa> getListapessoas(){
		return Listapessoas;
	}
	
	public boolean save (Pessoa pessoa) {
		if (pessoa != null) {
			Listapessoas.add(pessoa);
			return true;
		}
		return false;
	}
	
	public Pessoa search(String cpf) {
		for(Pessoa pessoa: Listapessoas) {
			if(pessoa.getcpf().equals(cpf)) {
				return pessoa;
			}
		}

		return null;
	}
	public boolean update(String cpf, String newName) {
		Pessoa pessoa = search(cpf);
		if(pessoa != null) {
			int index = Listapessoas.indexOf(pessoa);
			if(index != -1) {
				pessoa.setname(newName);
				Listapessoas.set(index,  pessoa);
				return true;
			}
		}
		return false;
	}
	public boolean remove(String cpf) {
		Pessoa pessoa = search(cpf);
		if(pessoa != null) {
			Listapessoas.remove(pessoa);
			return true;
		}
		return false;
	}

}
