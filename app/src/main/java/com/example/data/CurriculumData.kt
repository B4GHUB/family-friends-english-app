package com.example.data

import com.example.model.BookLevel
import com.example.model.Flashcard
import com.example.model.Question
import com.example.model.UnitTopic

object CurriculumData {

    val level1 = BookLevel(
        id = "ff1",
        title = "Family and Friends 1",
        subtitle = "Beginner Level (Oxford)",
        description = "Comprehensive practice units covering school things, toys, family, numbers, colors, body parts, animals, food, and clothes.",
        iconEmoji = "🎒",
        units = listOf(
            UnitTopic(
                id = 1,
                title = "Unit 1: School Things",
                description = "Learn classroom objects and supplies.",
                symbol = "✏️",
                vocabulary = listOf(
                    Flashcard(1, "Pen", "خودکار", "🖊️", "This is my pen."),
                    Flashcard(2, "Pencil", "مداد", "✏️", "I have a yellow pencil."),
                    Flashcard(3, "Book", "کتاب", "📖", "Open your book, please."),
                    Flashcard(4, "Bag", "کیف مدرسه", "🎒", "My bag is blue."),
                    Flashcard(5, "Rubber", "پاک‌کن", "🧹", "Can I borrow your rubber?")
                ),
                questions = listOf(
                    Question(1, "What is this? Click the correct school thing:", "✏️", listOf("Pen", "Pencil", "Book", "Bag"), 1, "A pencil is used for writing and drawing."),
                    Question(2, "Choose the correct word for این کتاب است:", "📖", listOf("Pen", "Book", "Bag", "Rubber"), 1, "Book means کتاب."),
                    Question(3, "Which object do you use to carry books?", "🎒", listOf("Pencil", "Bag", "Pen", "Ruler"), 1, "A bag is used to carry books and school items."),
                    Question(4, "What is this object? 🖊️", "🖊️", listOf("Pen", "Pencil", "Book", "Bag"), 0, "Pen is خودکار."),
                    Question(5, "What do you use to erase pencil marks? 🧹", "🧹", listOf("Rubber", "Book", "Pen", "Bag"), 0, "Rubber is پاک‌کن.")
                )
            ),
            UnitTopic(
                id = 2,
                title = "Unit 2: Toys",
                description = "Discover fun toys and games.",
                symbol = "🧸",
                vocabulary = listOf(
                    Flashcard(1, "Doll", "عروسک", "🪆", "She has a nice doll."),
                    Flashcard(2, "Ball", "توپ", "⚽", "Let's play with the ball!"),
                    Flashcard(3, "Teddy bear", "خرس عروسکی", "🧸", "I love my teddy bear."),
                    Flashcard(4, "Train", "قطار اسباب بازی", "🚂", "Choo choo! Here is the train."),
                    Flashcard(5, "Car", "ماشین اسباب‌بازی", "🚗", "Vroom! Fast red car.")
                ),
                questions = listOf(
                    Question(1, "What toy is round and bounces? ⚽", "⚽", listOf("Doll", "Train", "Ball", "Kite"), 2, "A ball bounces and is round."),
                    Question(2, "Choose the correct toy name for خرس عروسکی:", "🧸", listOf("Teddy bear", "Doll", "Train", "Ball"), 0, "Teddy bear means خرس عروسکی."),
                    Question(3, "What is this toy? 🚂", "🚂", listOf("Car", "Train", "Doll", "Ball"), 1, "Train is قطار."),
                    Question(4, "Which toy is a soft animal? 🧸", "Teddy bear", listOf("Ball", "Teddy bear", "Kite", "Train"), 1, "Teddy bear is a soft toy."),
                    Question(5, "What vehicle toy goes on tracks? 🚂", "🚂", listOf("Car", "Train", "Ball", "Doll"), 1, "Trains run on railway tracks.")
                )
            ),
            UnitTopic(
                id = 3,
                title = "Unit 3: Family Members",
                description = "Meet family members and relatives.",
                symbol = "👨‍👩‍👧‍👦",
                vocabulary = listOf(
                    Flashcard(1, "Mother / Mum", "مادر", "👩", "This is my mum."),
                    Flashcard(2, "Father / Dad", "پدر", "👨", "My dad is tall."),
                    Flashcard(3, "Brother", "برادر", "👦", "He is my brother."),
                    Flashcard(4, "Sister", "خواهر", "👧", "She is my sister."),
                    Flashcard(5, "Grandpa", "پدربزرگ", "👴", "Grandpa tells great stories.")
                ),
                questions = listOf(
                    Question(1, "Who is mother? 👩", "👩", listOf("Dad", "Mum", "Brother", "Sister"), 1, "Mum / Mother is مادر."),
                    Question(2, "Choose the correct word for برادر:", "👦", listOf("Sister", "Brother", "Dad", "Mum"), 1, "Brother means برادر."),
                    Question(3, "Who is father? 👨", "👨", listOf("Dad", "Brother", "Grandpa", "Sister"), 0, "Dad is پدر."),
                    Question(4, "What do we call a female sibling? 👧", "👧", listOf("Brother", "Sister", "Mum", "Dad"), 1, "Sister means خواهر."),
                    Question(5, "Who is our father's father? 👴", "👴", listOf("Grandpa", "Dad", "Brother", "Uncle"), 0, "Grandpa is پدربزرگ.")
                )
            ),
            UnitTopic(
                id = 4,
                title = "Unit 4: Numbers (1-10)",
                description = "Count from one to ten.",
                symbol = "🔢",
                vocabulary = listOf(
                    Flashcard(1, "One", "یک", "1️⃣", "One apple."),
                    Flashcard(2, "Three", "سه", "3️⃣", "Three little birds."),
                    Flashcard(3, "Five", "پنج", "5️⃣", "Five fingers."),
                    Flashcard(4, "Seven", "هفت", "7️⃣", "Seven days in a week."),
                    Flashcard(5, "Ten", "ده", "🔟", "Ten fingers on two hands.")
                ),
                questions = listOf(
                    Question(1, "How many is 5? 5️⃣", "5️⃣", listOf("Four", "Five", "Six", "Ten"), 1, "5 is Five (پنج)."),
                    Question(2, "Choose the English number for ۱۰:", "🔟", listOf("Eight", "Nine", "Ten", "Seven"), 2, "Ten means 10."),
                    Question(3, "What number comes after Four?", "🔢", listOf("Three", "Five", "Six", "Two"), 1, "Five comes after Four."),
                    Question(4, "Count: 1, 2, 3, 4, ... What's next?", "🔢", listOf("Six", "Five", "Seven", "Ten"), 1, "Five (5) comes after 4."),
                    Question(5, "How many fingers on one hand? 🖐️", "🖐️", listOf("Three", "Five", "Ten", "Four"), 1, "One hand has 5 fingers.")
                )
            ),
            UnitTopic(
                id = 5,
                title = "Unit 5: Colours",
                description = "Explore beautiful colors.",
                symbol = "🎨",
                vocabulary = listOf(
                    Flashcard(1, "Red", "قرمز", "🔴", "The apple is red."),
                    Flashcard(2, "Blue", "آبی", "🔵", "The sky is blue."),
                    Flashcard(3, "Yellow", "زرد", "🟡", "The sun is yellow."),
                    Flashcard(4, "Green", "سبز", "🟢", "The grass is green."),
                    Flashcard(5, "Pink", "صورتی", "🩷", "Her dress is pink.")
                ),
                questions = listOf(
                    Question(1, "What color is the sky? 🔵", "🔵", listOf("Red", "Blue", "Yellow", "Green"), 1, "The sky is blue."),
                    Question(2, "Choose the color for قرمز:", "🔴", listOf("Green", "Blue", "Red", "Yellow"), 2, "Red means قرمز."),
                    Question(3, "What color is a banana? 🟡", "🟡", listOf("Red", "Yellow", "Blue", "Green"), 1, "Bananas are yellow."),
                    Question(4, "What color is grass? 🟢", "🟢", listOf("Green", "Red", "Blue", "Yellow"), 0, "Grass is green."),
                    Question(5, "What color is a pink rose? 🩷", "🩷", listOf("Pink", "Blue", "Yellow", "Green"), 0, "Pink means صورتی.")
                )
            ),
            UnitTopic(
                id = 6,
                title = "Unit 6: Face and Body",
                description = "Learn parts of the face and body.",
                symbol = "👀",
                vocabulary = listOf(
                    Flashcard(1, "Eyes", "چشم‌ها", "👀", "I see with my eyes."),
                    Flashcard(2, "Ears", "گوش‌ها", "👂", "I hear with my ears."),
                    Flashcard(3, "Nose", "بینی", "👃", "I smell flowers with my nose."),
                    Flashcard(4, "Mouth", "دهان", "👄", "Open your mouth.")
                ),
                questions = listOf(
                    Question(1, "What do you use to see? 👀", "👀", listOf("Ears", "Eyes", "Nose", "Mouth"), 1, "We see with our eyes."),
                    Question(2, "Choose the correct word for گوش‌ها:", "👂", listOf("Eyes", "Ears", "Mouth", "Nose"), 1, "Ears means گوش‌ها."),
                    Question(3, "What do you use to smell? 👃", "👃", listOf("Nose", "Eyes", "Ears", "Mouth"), 0, "Nose is بینی."),
                    Question(4, "What do you use to speak and eat? 👄", "👄", listOf("Mouth", "Nose", "Eyes", "Ears"), 0, "Mouth is دهان.")
                )
            ),
            UnitTopic(
                id = 7,
                title = "Unit 7: Animals & Pets",
                description = "Discover cute animals and pets.",
                symbol = "🐱",
                vocabulary = listOf(
                    Flashcard(1, "Cat", "گربه", "🐱", "The cat says meow."),
                    Flashcard(2, "Dog", "سگ", "🐶", "The dog wags its tail."),
                    Flashcard(3, "Bird", "پرنده", "🐦", "The bird can fly."),
                    Flashcard(4, "Fish", "ماهی", "🐟", "The fish swims in water.")
                ),
                questions = listOf(
                    Question(1, "What animal says meow? 🐱", "🐱", listOf("Dog", "Cat", "Bird", "Fish"), 1, "Cats say meow."),
                    Question(2, "Choose the animal that swims in water: 🐟", "🐟", listOf("Dog", "Cat", "Fish", "Bird"), 2, "Fish swim in water."),
                    Question(3, "What animal barks? 🐶", "🐶", listOf("Cat", "Dog", "Bird", "Fish"), 1, "Dogs bark."),
                    Question(4, "What pet can fly in the sky? 🐦", "🐦", listOf("Bird", "Fish", "Cat", "Dog"), 0, "Birds have wings and fly.")
                )
            ),
            UnitTopic(
                id = 8,
                title = "Unit 8: Food & Drink",
                description = "Learn delicious food and drinks.",
                symbol = "🍎",
                vocabulary = listOf(
                    Flashcard(1, "Apple", "سیب", "🍎", "An apple a day keeps the doctor away."),
                    Flashcard(2, "Banana", "موز", "🍌", "Monkeys love bananas."),
                    Flashcard(3, "Sandwich", "ساندویچ", "🥪", "I have a cheese sandwich."),
                    Flashcard(4, "Milk", "شیر", "🥛", "Drink your milk for strong bones.")
                ),
                questions = listOf(
                    Question(1, "What fruit is red and crunchy? 🍎", "🍎", listOf("Banana", "Apple", "Milk", "Sandwich"), 1, "An apple is red and crunchy."),
                    Question(2, "Choose the word for شیر:", "🥛", listOf("Milk", "Apple", "Banana", "Sandwich"), 0, "Milk means شیر."),
                    Question(3, "What yellow fruit do monkeys eat? 🍌", "🍌", listOf("Apple", "Banana", "Milk", "Sandwich"), 1, "Banana is موز."),
                    Question(4, "What food is made with two slices of bread? 🥪", "🥪", listOf("Sandwich", "Apple", "Milk", "Banana"), 0, "A sandwich.")
                )
            )
        )
    )

    val level2 = BookLevel(
        id = "ff2",
        title = "Family and Friends 2",
        subtitle = "Elementary Level (Oxford)",
        description = "Advanced practice units covering daily routines, jobs, places in town, weather, clothes, wild animals, and sports.",
        iconEmoji = "🌟",
        units = listOf(
            UnitTopic(
                id = 1,
                title = "Unit 1: Daily Routines",
                description = "Talk about everyday activities and schedule.",
                symbol = "⏰",
                vocabulary = listOf(
                    Flashcard(1, "Get up", "بیدار شدن", "🛏️", "I get up at 7 o'clock."),
                    Flashcard(2, "Have breakfast", "صبحانه خوردن", "🍳", "I have breakfast in the morning."),
                    Flashcard(3, "Go to school", "رفتن به مدرسه", "🏫", "I go to school with my friends."),
                    Flashcard(4, "Play football", "فوتبال بازی کردن", "⚽", "We play football in the afternoon."),
                    Flashcard(5, "Do homework", "انجام تکالیف", "📝", "I do my homework after school.")
                ),
                questions = listOf(
                    Question(1, "What do you do in the morning after getting up? 🍳", "🍳", listOf("Have breakfast", "Go to bed", "Sleep", "Watch TV"), 0, "You have breakfast in the morning."),
                    Question(2, "Translate بیدار شدن to English:", "🛏️", listOf("Go to school", "Get up", "Play", "Have lunch"), 1, "Get up means بیدار شدن."),
                    Question(3, "Where do students go every morning? 🏫", "🏫", listOf("Park", "School", "Zoo", "Cinema"), 1, "Pupils go to school."),
                    Question(4, "What action is this? ⚽", "⚽", listOf("Play football", "Read book", "Sleep", "Cook"), 0, "Playing football."),
                    Question(5, "What do you do with your books and pen after school? 📝", "📝", listOf("Do homework", "Sleep", "Play", "Eat"), 0, "You do your homework.")
                )
            ),
            UnitTopic(
                id = 2,
                title = "Unit 2: Jobs",
                description = "Learn different professions and jobs.",
                symbol = "👩‍⚕️",
                vocabulary = listOf(
                    Flashcard(1, "Teacher", "معلم", "👩‍🏫", "She is an English teacher."),
                    Flashcard(2, "Doctor", "پزشک / دکتر", "👨‍⚕️", "The doctor helps sick people."),
                    Flashcard(3, "Firefighter", "آتش‌نشان", "🚒", "The firefighter puts out fires."),
                    Flashcard(4, "Pilot", "خلبان", "✈️", "The pilot flies airplanes."),
                    Flashcard(5, "Chef", "سرآشپز", "👨‍🍳", "The chef cooks delicious food.")
                ),
                questions = listOf(
                    Question(1, "Who works in a school teaching pupils? 👩‍🏫", "👩‍🏫", listOf("Doctor", "Teacher", "Pilot", "Firefighter"), 1, "A teacher works in a school."),
                    Question(2, "Choose the job for آتش‌نشان:", "🚒", listOf("Pilot", "Firefighter", "Doctor", "Teacher"), 1, "Firefighter means آتش‌نشان."),
                    Question(3, "Who flies a big airplane? ✈️", "✈️", listOf("Pilot", "Teacher", "Doctor", "Firefighter"), 0, "A pilot flies airplanes."),
                    Question(4, "Who helps sick people in a hospital? 👨‍⚕️", "👨‍⚕️", listOf("Teacher", "Doctor", "Pilot", "Firefighter"), 1, "A doctor helps sick people."),
                    Question(5, "Who cooks meals in a restaurant kitchen? 👨‍🍳", "👨‍🍳", listOf("Chef", "Pilot", "Doctor", "Teacher"), 0, "A chef is سرآشپز.")
                )
            ),
            UnitTopic(
                id = 3,
                title = "Unit 3: Places in Town",
                description = "Explore places around your city or town.",
                symbol = "🏙️",
                vocabulary = listOf(
                    Flashcard(1, "Hospital", "بیمارستان", "🏥", "Doctors work at the hospital."),
                    Flashcard(2, "Park", "پارک", "🌳", "Children play in the park."),
                    Flashcard(3, "Supermarket", "فروشگاه بزرگ", "🛒", "We buy food at the supermarket."),
                    Flashcard(4, "Zoo", "باغ وحش", "🦁", "We can see lions at the zoo."),
                    Flashcard(5, "Library", "کتابخانه", "📚", "We read books at the library.")
                ),
                questions = listOf(
                    Question(1, "Where do you go to see wild animals like lions? 🦁", "🦁", listOf("School", "Zoo", "Hospital", "Supermarket"), 1, "You visit wild animals at the zoo."),
                    Question(2, "Translate بیمارستان to English:", "🏥", listOf("Park", "Hospital", "Zoo", "Supermarket"), 1, "Hospital means بیمارستان."),
                    Question(3, "Where do children play on swings and slides? 🌳", "🌳", listOf("Hospital", "Park", "Supermarket", "Zoo"), 1, "Children play in the park."),
                    Question(4, "Where do you borrow and read books quietly? 📚", "📚", listOf("Library", "Park", "Zoo", "Hospital"), 0, "Library is کتابخانه."),
                    Question(5, "Where do you buy groceries and food? 🛒", "🛒", listOf("Supermarket", "Hospital", "Park", "Zoo"), 0, "Supermarket is where we buy food.")
                )
            ),
            UnitTopic(
                id = 4,
                title = "Unit 4: Weather & Seasons",
                description = "Describe the weather outside.",
                symbol = "🌤️",
                vocabulary = listOf(
                    Flashcard(1, "Sunny", "آفتابی", "☀️", "It is sunny and hot today."),
                    Flashcard(2, "Rainy", "بارانی", "🌧️", "Take your umbrella, it's rainy."),
                    Flashcard(3, "Cloudy", "ابری", "☁️", "The sky is cloudy."),
                    Flashcard(4, "Windy", "بادی", "💨", "It is windy outside."),
                    Flashcard(5, "Snowy", "برفی", "❄️", "Let's build a snowman in snowy weather.")
                ),
                questions = listOf(
                    Question(1, "What weather do you need an umbrella for? 🌧️", "🌧️", listOf("Sunny", "Rainy", "Windy", "Hot"), 1, "Rainy weather requires an umbrella."),
                    Question(2, "Translate آفتابی to English:", "☀️", listOf("Rainy", "Cloudy", "Sunny", "Windy"), 2, "Sunny means آفتابی."),
                    Question(3, "When white clouds cover the sky, it is: ☁️", "☁️", listOf("Cloudy", "Sunny", "Windy", "Snowy"), 0, "Cloudy means ابری."),
                    Question(4, "What weather brings white snowflakes? ❄️", "❄️", listOf("Snowy", "Sunny", "Rainy", "Windy"), 0, "Snowy means برفی."),
                    Question(5, "What weather makes trees sway strongly? 💨", "💨", listOf("Windy", "Sunny", "Rainy", "Cloudy"), 0, "Windy weather.")
                )
            ),
            UnitTopic(
                id = 5,
                title = "Unit 5: Clothes",
                description = "Learn names of clothing items.",
                symbol = "👕",
                vocabulary = listOf(
                    Flashcard(1, "Jacket", "کاپشن / ژاکت", "🧥", "Put on your warm jacket."),
                    Flashcard(2, "Trousers", "شلوار", "👖", "My trousers are blue."),
                    Flashcard(3, "Shoes", "کفش", "👟", "Tie your shoes before running."),
                    Flashcard(4, "Hat", "کلاه", "👒", "Wear a hat when it's sunny.")
                ),
                questions = listOf(
                    Question(1, "What do you wear on your feet? 👟", "👟", listOf("Hat", "Jacket", "Shoes", "Trousers"), 2, "Shoes are worn on feet."),
                    Question(2, "Translate شلوار to English:", "👖", listOf("Jacket", "Trousers", "Hat", "Shoes"), 1, "Trousers means شلوار."),
                    Question(3, "What do you wear on your head? 👒", "👒", listOf("Hat", "Shoes", "Jacket", "Trousers"), 0, "Hat is کلاه."),
                    Question(4, "What warm outerwear do you wear in winter? 🧥", "🧥", listOf("Jacket", "Hat", "Shoes", "Trousers"), 0, "Jacket means کاپشن.")
                )
            ),
            UnitTopic(
                id = 6,
                title = "Unit 6: Wild Animals",
                description = "Discover animals from jungles and safaris.",
                symbol = "🦁",
                vocabulary = listOf(
                    Flashcard(1, "Elephant", "فیل", "🐘", "The elephant is very big."),
                    Flashcard(2, "Monkey", "میمون", "🐒", "Monkeys climb trees easily."),
                    Flashcard(3, "Lion", "شیر", "🦁", "The lion is the king of the jungle."),
                    Flashcard(4, "Zebra", "گورخر", "🦓", "Zebras have black and white stripes.")
                ),
                questions = listOf(
                    Question(1, "What animal has a very long trunk? 🐘", "🐘", listOf("Lion", "Elephant", "Monkey", "Zebra"), 1, "An elephant has a trunk."),
                    Question(2, "Which animal has black and white stripes? 🦓", "🦓", listOf("Zebra", "Lion", "Elephant", "Monkey"), 0, "Zebra means گورخر."),
                    Question(3, "Who is known as the king of the jungle? 🦁", "🦁", listOf("Lion", "Monkey", "Elephant", "Zebra"), 0, "The lion is king."),
                    Question(4, "What animal loves bananas and climbs trees? 🐒", "🐒", listOf("Monkey", "Lion", "Zebra", "Elephant"), 0, "Monkeys climb trees.")
                )
            )
        )
    )

    val allLevels = listOf(level1, level2)
}
