import random

words = ["apple", "mango", "grapes", "python", "orange"]

word = random.choice(words)

guessed_word = ["_"] * len(word)

guessed_letters = []

wrong_guesses = 0

max_wrong_guesses = 6

print("===== Welcome to Hangman Game =====")

while wrong_guesses < max_wrong_guesses and "_" in guessed_word:

    print("\nWord:", " ".join(guessed_word))
    print("Remaining Chances:", max_wrong_guesses - wrong_guesses)

    guess = input("Enter a letter: ").lower()

    if len(guess) != 1 or not guess.isalpha():
        print("Enter only one alphabet.")
        continue

    if guess in guessed_letters:
        print("Letter already guessed.")
        continue

    guessed_letters.append(guess)

    if guess in word:
        print("Correct!")

        for i in range(len(word)):
            if word[i] == guess:
                guessed_word[i] = guess
    else:
        print("Wrong!")
        wrong_guesses += 1

if "_" not in guessed_word:
    print("\nCongratulations! You Won!")
    print("Word:", word)
else:
    print("\nGame Over!")
    print("Correct Word:", word)