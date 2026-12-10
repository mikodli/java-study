package day22;

class Test6 {

    static class Animal {

        public String sound() {
            return "Animal";
        }
    }

    static class Dog extends Animal {

        @Override
        public String sound() {
            return "Woof";
        }
    }

    static class Box<T> {

        private T item;

        public void set(T item) {
            this.item = item;
        }

        public T get() {
            return item;
        }
    }

    public static void main(String[] args) {

        Animal animal = new Dog();

        System.out.println(animal.sound());

        Box<Animal> animalBox = new Box<>();

        animalBox.set(new Dog());

        System.out.println(
            animalBox.get().sound()
        );

        Box<Dog> dogBox = new Box<>();

        dogBox.set(new Dog());

        System.out.println(
            dogBox.get().sound()
        );

        // TODO 1:
        // dogBox를 animalBox에 대입하는 코드 작성
        // 컴파일 오류가 발생하면 주석 처리
        //dogBox.set(new Animal);
    }
    
    /*
    
	1. 출력되는 3줄을 작성해라.
	Woof
	Woof
	Woof

	
	2. TODO 1을 작성하고 컴파일 가능 여부를 설명해라.
	컴파일 불가능
	
	3. Animal animal = new Dog();가 가능한 이유는?
	Dog가 animal을 상속하고 있기 때문
	
	4. Box<Animal>에 new Dog()를 저장하는 것이 가능한 이유는?
	Animal이 Dog를 상속하고있기 때문에.
	
	5. Box<Dog>을 Box<Animal> 변수에 직접 대입할 수 없는 이유는?
	상속관계에 있어도 대입된 타입이 다르면 대입할 수 없음
	
	6. animalBox.get()의 컴파일 시점 반환 타입은 무엇인가?
	Animal 타입
	
	7. 다음 코드가 컴파일 가능한지 판단하고 이유를 설명해라.
	Box<Animal> box = new Box<>();
	
	box.set(new Dog());
	
	Dog dog = box.get();
    불가능 box.get()의 타입은 Animal 이라 Dog 타입에 그냥 선언할 수 없음
    
     */
    
}