## BDI agents simulation platform instruction manual

*version 1.0, released on 4 Sep., 2023*



This is the main interface of **BDI agents simulation platform**.

![bdi1](../../doc/instruction%20manual%20pic/bdi1.png)



In the next 3 stages, this manual will introduce the "initial", "random" and "user_define" modes in turn separately, please choose the reading content according to your needs.



1. Initial mode
   In this mode, the environment is generated according to the following two files:

   ../config/agent.txt

   ../config/env.txt

   you can view their syntax and file format at [here](../../doc/Instruction manual/configFileSyntax.md)
2. 
   It is fixed as shown in the following figure:

   ![bdi2](../../doc/instruction%20manual%20pic/bdi2.png)

   1.1 Initialize agent

   Left click agent figure, the following menu will appear.

   <img src="../../doc/instruction%20manual%20pic/bdi3.png" alt="bdi3" style="zoom:50%;" />

   Follow steps 1.1.1 to 1.1.3 to initialize one agent.

   1.1.1 Set sense range

   ![pic1.1.1](../../doc/instruction%20manual%20pic/pic1.1.1.png)

   Set sense range for the agent, press "Yes" to complete.

   1.1.2 Set agent type

   FIFO = First In First Out

   RR = Round Robin

   Different types of agents have different decision logic.

   1.1.3 Add goal

   Add at least one goal for the agent to execute.

   After steps 1.1.1 to 1.1.3, IDEA will output following message:

   ![pic1.1.3](../../doc/instruction%20manual%20pic/pic1.1.3.png)

   1.1.4 Delete goal

   If you want to delete goal or agent, just click "Delete goal".

   After this step, IDEA will output following message:

   ![pic1.1.4](../../doc/instruction%20manual%20pic/pic1.1.4.png)

   1.2 Add / Delete item(s)

   1.2.1 Add item(s)

   Right click any blank grid, the following menu will appear.

   <img src="../../doc/instruction%20manual%20pic/pic1.2.1.png" alt="pic1.2.1" style="zoom:50%;" />

   

   You can **add up to one item** you need in a grid.

   1.2.2 Delete item(s)

   Right click any grid include item, then click "Delete item".

   The grid will transfer to  empty, then you can add the items you need as described in step 1.2.1.

   1.3 Activate simulation platform

   After you initialize at least one agent, you can activate the simulation platform through click "Set already" button.
   ![pic1.3](../../doc/instruction%20manual%20pic/pic1.3.png)

   1.4 Run simulation

   ![pic1.4](../../doc/instruction%20manual%20pic/pic1.4.png)

   1.4.1 Run simulation

   Click "Run" button to run the whole simulation process.

   1.4.2 Show each step

   Click "Next" button to show the next step.

   Click "Back" button to show the previous step.

   1.5 Exit and back to home page

   <img src="../../doc/instruction%20manual%20pic/pic1.5.png" alt="pic1.5" style="zoom:80%;" />

   Click "Home" button to go back to the home page, where you can transfer to other modes.



2. Random mode

   In this mode, the environment is generated randomly.

   Here are a few random examples:

   e.g.1

   ![pic2-1](../../doc/instruction%20manual%20pic/pic2-1.png)

   e.g.2

   ![pic2-2](../../doc/instruction%20manual%20pic/pic2-2.png)

   e.g.3

   ![pic2-3](../../doc/instruction%20manual%20pic/pic2-3.png)

   In this mode you can execute all the operations which you can do in **Initial mode**.

   Please refer to the section 1 for operation details.

   

3. User define mode

   In this mode, all agents and items in the environment are customized by the use.

   When user choose this mode, following interface will be displayed. 

   ![pic3](../../doc/instruction%20manual%20pic/pic3.png)

   3.1 select file

   Click "View env File" button to add custom environment file.

   Click "View agent File" button to add custom agent file.

   3.2 create environment

   ![pic3-2](../../doc/instruction%20manual%20pic/pic3-2.png)

   After adding both custom environment file and custom agent file, user can click "Confirm" button to create new environment. 

   If miss any one of two file, the interface will turn to all blank, and IDEA will output a error message.

   In this mode you can execute all the operations which you can do in **Initial mode**.

   Please refer to the section 1 for operation details.







 

