package day23;

import java.util.*;

class Test3 {

    static class Animal {

        private String name;

        Animal(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }
    }

    static class Dog extends Animal {
        Dog(String name) {
            super(name);
        }
    }

    static class Cat extends Animal {
        Cat(String name) {
            super(name);
        }
    }

    // TODO 1:
    // addDog() 메서드 구현
    //
    // List<? super Dog>을 받아
    // new Dog("초코")를 추가할 것
    static void addDog(List<? super Dog> list) {
    	list.add(new Dog("초코"));
    }

    public static void main(String[] args) {

        List<Dog> dogs = new ArrayList<>();
        List<Animal> animals = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        List<Cat> cats = new ArrayList<>();

        // TODO 2:
        // addDog()에 dogs 전달
        addDog(dogs);
        
        // TODO 3:
        // addDog()에 animals 전달
        addDog(animals);
        
        // TODO 4:
        // addDog()에 objects 전달
        addDog(objects);
        
        // 코드 A
        // addDog(cats);
        
        
        List<? super Dog> destination = animals;

        // 코드 B
        destination.add(new Dog("바둑이"));

        // 코드 C
        //destination.add(new Animal("동물"));

        // 코드 D
        Object obj = destination.get(0);

        // 코드 E
        // Dog dog = destination.get(0);

        // TODO 5:
        // animals에 저장된 동물의 이름을
        // 순서대로 출력할 것
        for(Animal a : animals) {
        	System.out.println(a.getName());
        }
        
        
    }
    
    /*
    
    1. TODO 1~5를 구현하고 출력되는 동물 이름을 작성해라. (10점)
    초코
    바둑이
    
	2. 코드 A~E 각각 컴파일 가능 여부와 이유를 설명해라. (6점)
	A : 불가능 addDog() 메서드는 List<? super Dog> list Dog보다 상위 클래스를 제한하기 때문에 cats 는 Animal을 상속하므로 불가능
	B : 가능
	C : 불가능 super Dog 라해서 List<? super Dog> 이 List<Animal>을 가능하게 하진 않음
	D : 가능
	E : 불가능 destination 은 List<? super Dog> Dog 보다 넓은 타입일 수 있기에 Dog dog 에 = 할수 없음
	
	3. <? super Dog>는 Dog를 추가할 수 있는데도 get()의 반환값을 Dog 변수에 바로 저장할 수 없는 이유는? (4점)
	 불가능 destination 은 List<? super Dog> Dog 보다 넓은 타입일 수 있기에 Dog dog 에 = 할수 없음
	 
     */
    
}