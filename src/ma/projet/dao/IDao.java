package ma.projet.dao;

import com.sun.tools.javac.util.List;

public interface IDao<T> {
	boolean creat(T objet);
	T findById(int id );
	List<T> findAll();
	

}
