package day23;

import java.util.*;

class Test2 {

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
    // List<? extends Animal>을 매개변수로 받아
    // 모든 동물의 이름을 출력하는
    // printAnimals() 메서드 작성
    static void printAnimals(List<? extends Animal> animals) {
    	
    	for(Animal a : animals) {
    		System.out.println(a.getName());
    	}
    	
    }
    
    
    public static void main(String[] args) {

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog("초코"));

        List<Cat> cats = new ArrayList<>();
        cats.add(new Cat("나비"));

        // TODO 2:
        // dogs를 printAnimals()에 전달
        printAnimals(dogs);
        
        // TODO 3:
        // cats를 printAnimals()에 전달
        printAnimals(cats);
        List<? extends Animal> animals = dogs;
        
        // 코드 A
        // animals.add(new Dog("바둑이"));
        
        // 코드 B
        Animal first = animals.get(0);

        // 코드 C
        // Dog dog = animals.get(0);

        // 코드 D
        animals.clear();

        List<?> unknown = cats;

        // 코드 E
        // unknown.add(new Cat("냥이"));

        // 코드 F
        unknown.add(null);

        // 코드 G
        Object value = unknown.get(0);
    }
    
    /*
    
	1. TODO 1~3을 구현하고 출력되는 동물 이름을 순서대로 작성해라. (8점)
	초코
	나비
	
	2. 코드 A~G 각각 컴파일 가능 여부를 판단하고, 불가능하다면 이유를 설명해라. (8점)
	A : 불가능 List<? extends Animal> animals = dogs; 에서 animals의 타입이 정확하게 정해지지 않았기 때문에 new Dog로 add가 불가능함
	B : 가능
	C : 불가능 animals.get(0)의 타입이 Animal 형이기때문에 Dog god = animals.get(0); 이 불가능
	D : 가능
	E : 불가능 List<?> unknown = cats; List<?>는 어떤 타입이 정확하게 들어올지 모르기 때문에 기본적으론 Object 형이라서
	F : 가능
	G : 가능
	
	3. <? extends Animal>에서 add(new Dog())는 불가능하지만 clear()는 가능한 이유는 무엇인가? (2점)
	clear 는 list 자체의 return및 매개변수를 받지 않는 메서드라
	
	4. List<?>에서 null을 추가할 수 있는 이유는? (2점)
	?는 어떤 타입의 객체인지 알 수 없기 때문에 null이추가 가능
	
     */
    
}