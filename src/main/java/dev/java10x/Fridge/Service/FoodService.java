package dev.java10x.Fridge.Service;

import dev.java10x.Fridge.model.Food;
import dev.java10x.Fridge.repository.FoodRespository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService{

    private final FoodRespository _foodRepository;

    public FoodService(FoodRespository _foodRepository) {
        this._foodRepository = _foodRepository;
    }

    //Listar
    public List<Food> getAll() {return _foodRepository.findAll();}
    //Criar
    public Food save(Food food){return _foodRepository.save(food);}
    //Deletar
    public void delete(Long id){_foodRepository.deleteById(id);}
}
