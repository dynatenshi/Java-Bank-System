public enum Options {
    CREATE("СОЗДАТЬ", "Создать новый аккаунт") {
        public void execute(String[] input) {
            try {
                String name = input[0];
                //int id = Integer.parseInt(input[2]);
                BankSystem.lastId++;
                AccountInfo accInfo = new AccountInfo(name, BankSystem.lastId);
                BankSystem.accounts.add(new BankAccount(accInfo));

                System.out.println("Аккаунт успешно создан!");
            }
            catch(Exception e) {
                displayErrorMessage("%Имя%");
                return;
            }
        }
    },
    WITHDRAW("ВЫВОД", "Вывод средств") {
        public void execute(String[] input) {
            try {
                int id = Integer.parseInt(input[0]);
                int sum = Integer.parseInt(input[1]);

                BankAccount acc = BankSystem.accounts.get(id-1);
                acc.setSum(acc.getSum()-sum);

                System.out.println("Средства успешно выведены!");
            }
            catch (Exception e) {
                displayErrorMessage("%ID_аккаунта% %Сумма%");
            }
        }
    },
    DEPOSIT("ВВОД", "Ввод средств") {
        public void execute(String[] input) {
            try {
                int id = Integer.parseInt(input[0]);
                int sum = Integer.parseInt(input[1]);

                BankAccount acc = BankSystem.accounts.get(id-1);
                acc.setSum(acc.getSum()+sum);

                System.out.println("Средства успешно поступили!");
            }
            catch (Exception e) {
                displayErrorMessage("%ID_аккаунта% %Сумма%");
            }
        }
    },
    TRANSFER("ПЕРЕВОД", "Перевод средств между аккаунтами") {
        public void execute(String[] input) {
            try {
                String sender_id = input[0];
                String receiver_id = input[1];
                String sum = input[2];

                String[] depositInput = new String[] { receiver_id, sum };
                String[] withdrawInput = new String[] { sender_id, sum };

                Options.DEPOSIT.execute(depositInput);
                Options.WITHDRAW.execute(withdrawInput);

                System.out.println("Перевод успешно выполнен!");
            }
            catch (Exception e) {
                displayErrorMessage("%ID_отправителя% %ID_получателя% %Сумма%");
            }
        }
    },
    LIST("СПИСОК", "Вывод списка всех аккаунтов") {
        public void execute(String[] input) {
            if (BankSystem.accounts.isEmpty()) {
                System.out.println("В данный момент отсутствуют зарегистрированные аккаунты");
                return;
            }
            for (int i = 0; i < BankSystem.accounts.size(); i++) {
                BankAccount acc = BankSystem.accounts.get(i);
                System.out.printf("%d. Имя:%s | ID:%s | Баланс:%s\n", i+1, acc.getName(), acc.getId(), acc.getSum());
            }
        }
    },
    HELP("ПОМОЩЬ", "Вывод данного экрана") {
        public void execute(String[] input) {
            BankSystem.displayOption();
        }
    },
    EXIT("ВЫХОД", "Выход из системы") {
        public void execute(String[] input) {
            System.out.println("Выход из приложения...");
            BankSystem.killProgram();
        }
    };

    private String name;
    private String description;

    Options(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public void displayErrorMessage(String prompt) {
        System.out.printf("Неверно введены данные\nФормат: %s\n", prompt);
    }

    public abstract void execute(String[] input);
}
