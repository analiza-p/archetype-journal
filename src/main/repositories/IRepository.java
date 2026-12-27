package repositories;

import java.util.List;

public interface IRepository<C, ID> { //C is a Class, ID is the equivalent of ID in that class
    public void add(C elem);
   // public bool remove(ID id); unneeded for now
    public List<C> findAll();
}
