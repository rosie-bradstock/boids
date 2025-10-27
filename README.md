Quick implementation of boids flocking algorithm in Java **GENAI USED**

This was done whilst I had some free time during university, before coursework started to pile up

I researched the algorithm and attempted an implementation in Java by using the basic boids rules illustrated in the pseudocode by Conrad Parker at http://www.kfish.org/boids/pseudocode.html

This is my first experience with JPanel and graphics in Java so it took a lot of fiddling and trial and error to get everything set up. My first attempt didn't work at all, as the boids did not flock together as described in the algorithm, so then later adjustments consisted of adjusting constants and fixing the separation, cohesion and alignment properties.

As this was intended to be a very quick and informal project, I used GenAI tools to assist in development - this came in particularly helpful in fixing the wrapping of the boids around the screen. My original method for wrapping was not working, and this took many attempts to correct. I'm not convinced this is handled in the best way at the moment, but it'll do for a prototype. Additionally, genAI was useful in correcting my initial values for the constants, and for error checking.

Perhaps I'll come back and redo this project if I have the time, I understand the basics of the algorithm but I feel the code could be written far more efficiently. 