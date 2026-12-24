package com.example.englishskilllab.data

import com.example.englishskilllab.model.Question
import com.example.englishskilllab.model.QuestionCategory

object QuestionBank {
    fun questions(): List<Question> {
        val syntax = syntaxQuestions()
        val lexical = lexicalQuestions()
        return syntax + lexical
    }

    fun syntaxQuestions(): List<Question> {
        val items = listOf(
            Triple("Choose the correct sentence.", listOf("She don't like tea.", "She doesn't like tea.", "She not likes tea.", "She is not liking tea."), 1),
            Triple("Which sentence uses the present perfect?", listOf("I went yesterday.", "I go every day.", "I have visited Bali.", "I am going tomorrow."), 2),
            Triple("Choose the correct passive form.", listOf("The report writes.", "The report was written.", "The report is writing.", "The report wrote."), 1),
            Triple("Which is a correct conditional sentence?", listOf("If I know, I tell you.", "If I knew, I would tell you.", "If I will know, I tell.", "If I knows, I tell."), 1),
            Triple("Choose the correct relative pronoun.", listOf("The man who called was polite.", "The man which called was polite.", "The man whom call was polite.", "The man whose calling."), 0),
            Triple("Which sentence uses the third conditional?", listOf("If I see him, I call.", "If I saw him, I would call.", "If I had seen him, I would have called.", "If I have seen him, I call."), 2),
            Triple("Choose the correct reported speech.", listOf("He said that he is tired.", "He said that he was tired.", "He says that he was tired.", "He told that he tired."), 1),
            Triple("Which sentence is grammatically correct?", listOf("Neither of the answers are correct.", "Neither of the answers is correct.", "Neither answer correct.", "Neither are answer."), 1),
            Triple("Choose the correct modal for an obligation.", listOf("You may leave.", "You might leave.", "You must wear a helmet.", "You could leave."), 2),
            Triple("Which is the correct subject-verb agreement?", listOf("The list of items are on the desk.", "The list of items is on the desk.", "The lists of item is on the desk.", "Items list are."), 1),
            Triple("Choose the correct preposition.", listOf("He is interested on biology.", "He is interested in biology.", "He is interested with biology.", "He is interested for biology."), 1),
            Triple("Which sentence uses a gerund correctly?", listOf("She avoids to speak loudly.", "She avoids speaking loudly.", "She avoiding speaking.", "She avoids speak loudly."), 1),
            Triple("Choose the correct article.", listOf("I saw an elephant.", "I saw a elephant.", "I saw elephant.", "I saw the elephants."), 0),
            Triple("Which sentence uses inversion correctly?", listOf("Never I have seen such art.", "Never have I seen such art.", "Have never I seen such art.", "Never seen have I such art."), 1),
            Triple("Choose the correct comparison.", listOf("This test is more easier.", "This test is easier.", "This test is easy than that.", "This test easier than."), 1),
            Triple("Which sentence contains a dangling modifier?", listOf("Walking to school, I saw a bird.", "After the rain stopped, we left.", "Running late, the bus was missed.", "While cooking, she called me."), 2),
            Triple("Choose the correct parallel structure.", listOf("She likes swimming, to sing, and dance.", "She likes swimming, singing, and dancing.", "She likes to swim, singing, dance.", "She likes swim, sing, dancing."), 1),
            Triple("Which phrase uses the infinitive form correctly?", listOf("I look forward to meet you.", "I look forward to meeting you.", "I look forward meeting you.", "I look forward meet you."), 1),
            Triple("Choose the correct use of 'since'.", listOf("I live here since 2020.", "I have lived here since 2020.", "I lived here since 2020.", "I live here for 2020."), 1),
            Triple("Which sentence uses a causative correctly?", listOf("We get it repair.", "We have it repaired.", "We make it repair.", "We got repaired it."), 1),
            Triple("Choose the correct quantifier.", listOf("There are much apples.", "There is many milk.", "There are few apples.", "There are little apples."), 2),
            Triple("Which verb form follows 'had better'?", listOf("to study", "studying", "study", "studies"), 2),
            Triple("Choose the correct tag question.", listOf("You are coming, are you?", "You are coming, aren't you?", "You are coming, don't you?", "You are coming, isn't you?"), 1),
            Triple("Which sentence is in the past perfect?", listOf("They left before I arrived.", "They had left before I arrived.", "They have left before I arrived.", "They leave before I arrived."), 1),
            Triple("Choose the correct word order.", listOf("Rarely he attends meetings.", "Rarely does he attend meetings.", "Does rarely he attend meetings.", "He rarely does attend meetings."), 1),
            Triple("Which sentence uses an elliptical clause correctly?", listOf("I can swim, and he too.", "I can swim, and so can he.", "I can swim, and also he can.", "I swim, and he can so."), 1),
            Triple("Choose the correct prepositional complement.", listOf("She is capable with swimming.", "She is capable of swimming.", "She is capable for swimming.", "She is capable to swimming."), 1),
            Triple("Which sentence contains correct noun plurality?", listOf("A men entered.", "Two men entered.", "Two man entered.", "Many man entered."), 1),
            Triple("Choose the correct use of 'would rather'.", listOf("I would rather to stay.", "I would rather stay.", "I would rather staying.", "I would rather stays."), 1),
            Triple("Which is a cleft sentence?", listOf("I saw the doctor.", "It was the doctor that I saw.", "The doctor was saw.", "I did saw the doctor."), 1),
            Triple("Choose the correct future perfect form.", listOf("I finish by Monday.", "I will finish Monday.", "I will have finished by Monday.", "I am finished by Monday."), 2),
            Triple("Which sentence uses 'no sooner' correctly?", listOf("No sooner had he arrived than it started raining.", "No sooner he arrived than it started raining.", "No sooner did he had arrived.", "No sooner arrived he."), 0),
            Triple("Choose the correct indirect question.", listOf("Tell me where is the station.", "Tell me where the station is.", "Tell me where does station is.", "Tell me the station where is."), 1),
            Triple("Which sentence has correct apostrophe use?", listOf("The teacher's books are here.", "The teachers book's are here.", "The teacher books are here.", "The teachers' is here."), 0),
            Triple("Choose the correct comparison of equality.", listOf("She is as tall than me.", "She is tall as me.", "She is as tall as me.", "She is the same tall me."), 2),
            Triple("Which sentence uses the subjunctive?", listOf("I insist that he is present.", "I insist that he be present.", "I insist to he being present.", "I insist he were present."), 1),
            Triple("Choose the correct question tag for 'Let's go'.", listOf("Let's go, isn't it?", "Let's go, shall we?", "Let's go, do we?", "Let's go, don't we?"), 1),
            Triple("Which sentence uses 'used to' correctly?", listOf("I used to play football.", "I used play football.", "I use to played football.", "I am used play football."), 0),
            Triple("Choose the correct present participle clause.", listOf("Because tired, she slept.", "She slept, feeling tired.", "Feeling tired was she.", "Tired feeling, she sleeps."), 1),
            Triple("Which sentence is in the past continuous?", listOf("We ate dinner.", "We were eating dinner.", "We have eaten dinner.", "We had ate dinner."), 1),
            Triple("Choose the correct use of 'as if'.", listOf("He acts as if he knows.", "He acts as he knows.", "He acts if he knew.", "He acts as knowing."), 0),
            Triple("Which sentence uses the emphatic do correctly?", listOf("I do like the course.", "I do liking the course.", "I does like the course.", "I am do like."), 0),
            Triple("Choose the correct placement of 'only'.", listOf("I only saw John yesterday.", "Only I saw yesterday John.", "I saw only yesterday John.", "Yesterday only saw I John."), 0),
            Triple("Which sentence uses a coordinating conjunction correctly?", listOf("I was late, for traffic was heavy.", "I was late but traffic.", "I was late traffic was heavy.", "I was late; for traffic heavy."), 0),
            Triple("Choose the correct phrase after 'not only'.", listOf("Not only she sings, but dances.", "Not only does she sing, but she also dances.", "Not only sing she, but she dances.", "Not only she does sing."), 1),
            Triple("Which sentence uses 'despite' correctly?", listOf("Despite of rain, we went.", "Despite the rain, we went.", "Despite rain is heavy.", "Despite for rain."), 1),
            Triple("Choose the correct subordinate clause.", listOf("Although he tired, he finished.", "Although tired, he finished.", "Although he is tired but he finished.", "Although tired and he finished."), 1),
            Triple("Which sentence uses a mixed conditional correctly?", listOf("If I studied, I pass.", "If I were taller, I would have joined.", "If I had studied, I pass.", "If I study, I would passed."), 1),
            Triple("Choose the correct correlative conjunction.", listOf("Both the report nor the chart.", "Neither the report nor the chart.", "Either the report neither the chart.", "Both nor report."), 1),
            Triple("Which sentence demonstrates correct adjective order?", listOf("A beautiful old Italian bag.", "A old beautiful Italian bag.", "An Italian beautiful old bag.", "A bag beautiful old Italian."), 0)
        )
        return items.mapIndexed { index, item ->
            Question(
                id = index + 1,
                category = QuestionCategory.SYNTAX,
                prompt = item.first,
                options = item.second,
                correctIndex = item.third,
                explanation = "Review the syntax rule demonstrated by this sentence.",
                reference = "Syntax: sentence structure, tense, agreement, modality, and clauses"
            )
        }
    }

    fun lexicalQuestions(): List<Question> {
        val items = listOf(
            Triple("What does 'scarce' mean?", listOf("Very common", "In short supply", "Extremely expensive", "Easy to find"), 1),
            Triple("Choose the closest synonym for 'reluctant'.", listOf("Unwilling", "Angry", "Accurate", "Certain"), 0),
            Triple("Choose the opposite of 'abundant'.", listOf("Plentiful", "Scarce", "Generous", "Large"), 1),
            Triple("What does 'meticulous' describe?", listOf("Very careful and precise", "Very fast", "Very noisy", "Very generous"), 0),
            Triple("Choose the correct meaning of 'brief'.", listOf("Short", "Bright", "Delayed", "Confident"), 0),
            Triple("What is a 'gadget'?", listOf("A small useful device", "A large building", "A musical note", "A type of clothing"), 0),
            Triple("Choose the synonym of 'enormous'.", listOf("Tiny", "Huge", "Ordinary", "Weak"), 1),
            Triple("What does 'transparent' literally mean?", listOf("Allowing light through", "Very heavy", "Completely empty", "Difficult to see"), 0),
            Triple("Choose the closest meaning of 'ancient'.", listOf("Very old", "Very modern", "Very small", "Very valuable"), 0),
            Triple("What does 'to hesitate' mean?", listOf("To pause before acting", "To finish quickly", "To travel abroad", "To agree immediately"), 0),
            Triple("Choose the antonym of 'generous'.", listOf("Kind", "Stingy", "Patient", "Helpful"), 1),
            Triple("What does 'fragile' describe?", listOf("Likely to break", "Very strong", "Easy to carry", "Highly colorful"), 0),
            Triple("Choose the correct collocation.", listOf("Make a decision", "Do a decision", "Have a decision", "Take a decision"), 0),
            Triple("Which word means 'able to recover quickly'?", listOf("Resilient", "Rigid", "Remote", "Rigid"), 0),
            Triple("Choose the best synonym for 'ambiguous'.", listOf("Clear", "Uncertain", "Simple", "Modern"), 1),
            Triple("What does 'to underestimate' mean?", listOf("To judge too low", "To judge too high", "To explain clearly", "To count carefully"), 0),
            Triple("Choose the correct word: The result was ______.", listOf("significance", "significant", "significantly", "signify"), 1),
            Triple("Which word is a noun?", listOf("Analyze", "Analysis", "Analytical", "Analytically"), 1),
            Triple("Choose the adjective form of 'success'.", listOf("Succeed", "Successful", "Successfully", "Succession"), 1),
            Triple("What does 'moderate' mean in 'moderate temperature'?", listOf("Neither high nor low", "Very high", "Very low", "Changing rapidly"), 0),
            Triple("Choose the synonym of 'disclose'.", listOf("Reveal", "Hide", "Repair", "Delay"), 0),
            Triple("What does 'mandatory' mean?", listOf("Required", "Optional", "Forbidden", "Secret"), 0),
            Triple("Choose the correct phrasal verb for 'cancel'.", listOf("Call off", "Call in", "Call up", "Call through"), 0),
            Triple("Which word means 'a person who is difficult to please'?", listOf("Fastidious", "Generous", "Timid", "Modest"), 0),
            Triple("Choose the collocation.", listOf("Catch a mistake", "Make a mistake", "Do a mistake", "Create a mistake"), 1),
            Triple("What does 'novel' mean as an adjective?", listOf("New and unusual", "Old and familiar", "Long and difficult", "Short and clear"), 0),
            Triple("Choose the opposite of 'diminish'.", listOf("Increase", "Reduce", "Remove", "Limit"), 0),
            Triple("What is 'curiosity'?", listOf("A desire to know", "A fear of change", "A strong argument", "A sudden decision"), 0),
            Triple("Choose the best meaning of 'inevitable'.", listOf("Certain to happen", "Easy to prevent", "Highly unlikely", "Immediately finished"), 0),
            Triple("Which word means 'to make something more powerful'?", listOf("Enhance", "Endanger", "Enclose", "Endorse"), 0),
            Triple("Choose the correct word: She speaks ______.", listOf("fluency", "fluent", "fluently", "fluents"), 2),
            Triple("What does 'obsolete' mean?", listOf("No longer in use", "Recently invented", "Very expensive", "Highly efficient"), 0),
            Triple("Choose the synonym of 'vulnerable'.", listOf("Exposed", "Protected", "Confident", "Stable"), 0),
            Triple("What is an 'incentive'?", listOf("Something that motivates", "A legal restriction", "A physical barrier", "A written report"), 0),
            Triple("Choose the antonym of 'expand'.", listOf("Contract", "Develop", "Stretch", "Grow"), 0),
            Triple("What does 'to comply' mean?", listOf("To follow a rule", "To refuse a request", "To forget a deadline", "To leave secretly"), 0),
            Triple("Choose the correct idiom meaning 'to stop trying'.", listOf("Give up", "Set up", "Look up", "Take up"), 0),
            Triple("Which word means 'showing no fear'?", listOf("Fearless", "Fearful", "Fearing", "Fear"), 0),
            Triple("Choose the closest meaning of 'substantial'.", listOf("Large or important", "Tiny", "Temporary", "Harmful"), 0),
            Triple("What does 'to allocate' mean?", listOf("To distribute for a purpose", "To collect randomly", "To hide completely", "To destroy permanently"), 0),
            Triple("Choose the correct adjective: a ______ person.", listOf("ambition", "ambitious", "ambitiously", "ambitioned"), 1),
            Triple("What does 'biased' mean?", listOf("Showing unfair preference", "Completely neutral", "Highly accurate", "Easy to understand"), 0),
            Triple("Choose the synonym of 'accurate'.", listOf("Correct", "Rapid", "Flexible", "Simple"), 0),
            Triple("What is 'consensus'?", listOf("General agreement", "A private disagreement", "A detailed plan", "A formal accusation"), 0),
            Triple("Choose the correct collocation.", listOf("Take a risk", "Do a risk", "Make a risk", "Get a risk"), 0),
            Triple("What does 'to postpone' mean?", listOf("To arrange for later", "To arrange for now", "To cancel forever", "To repeat quickly"), 0),
            Triple("Choose the antonym of 'optimistic'.", listOf("Pessimistic", "Realistic", "Energetic", "Logical"), 0),
            Triple("What does 'plausible' mean?", listOf("Seeming reasonable", "Absolutely false", "Very unusual", "Impossible to explain"), 0),
            Triple("Choose the correct noun form: She made a ______.", listOf("contribute", "contribution", "contributing", "contributory"), 1),
            Triple("What does 'coherent' mean?", listOf("Clear and logically connected", "Random and unclear", "Short and noisy", "Secret and private"), 0)
        )
        return items.mapIndexed { index, item ->
            Question(
                id = 51 + index,
                category = QuestionCategory.LEXICAL,
                prompt = item.first,
                options = item.second,
                correctIndex = item.third,
                explanation = "Review the word meaning, synonym, antonym, or collocation used here.",
                reference = "Lexical: word meaning, synonyms, antonyms, derivatives, collocations, and idioms"
            )
        }
    }
}
