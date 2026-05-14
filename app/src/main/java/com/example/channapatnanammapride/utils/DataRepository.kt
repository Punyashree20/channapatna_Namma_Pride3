package com.example.channapatnanammapride.utils

import com.example.channapatnanammapride.data.model.Artisan

object DataRepository {
    val artisans = listOf(
        Artisan(
            "123456", "Srinivas", "ಶ್ರೀನಿವಾಸ್", 4.8f, "25 Years", "೨೫ ವರ್ಷ",
            "A master of 'Aale Mara' wood carving. Srinivas has been perfecting the art of wooden puzzles for over two decades.",
            "ಆಲೆ ಮರ ಕೆತ್ತನೆಯಲ್ಲಿ ನಿಪುಣರು. ಇವರು ಎರಡು ದಶಕಗಳಿಂದ ಮರದ ಪದಬಂಧಗಳನ್ನು ತಯಾರಿಸುವ ಕಲೆಯಲ್ಲಿ ಪರಿಣತಿ ಹೊಂದಿದ್ದಾರೆ.",
            "Intricate Puzzles", "ಸಂಕೀರ್ಣ ಪದಬಂಧಗಳು", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=400&auto=format&fit=crop",
            "srinivas@upi",
            12.6518, 77.2006
        ),
        Artisan(
            "654321", "Manjunath", "ಮಂಜುನಾಥ್", 4.9f, "30 Years", "೩೦ ವರ್ಷ",
            "Specializes in the lathe-turning process. His spinning tops are famous for their perfect balance and vibrant colors.",
            "ಲೇತ್ ಯಂತ್ರದ ಕೆಲಸದಲ್ಲಿ ಪರಿಣಿತರು. ಇವರ ಬುಗುರಿಗಳು ತಮ್ಮ ಸಮತೋಲನ ಮತ್ತು ಸುಂದರ ಬಣ್ಣಗಳಿಗೆ ಹೆಸರುವಾಸಿ.",
            "Spinning Tops", "ಬುಗುರಿಗಳು", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?q=80&w=400&auto=format&fit=crop",
            "manjunath@upi",
            12.6550, 77.2100
        ),
        Artisan(
            "987654", "Gayathri", "ಗಾಯತ್ರಿ", 4.7f, "15 Years", "೧೫ ವರ್ಷ",
            "Expert in natural lac application. Gayathri is known for her innovative use of turmeric and indigo dyes.",
            "ನೈಸರ್ಗಿಕ ಬಣ್ಣ ಹಚ್ಚುವಲ್ಲಿ ತಜ್ಞರು. ಅರಿಸಿನ ಮತ್ತು ಇಂಡಿಗೊ ಬಣ್ಣಗಳ ಬಳಕೆಯಲ್ಲಿ ಗಾಯತ್ರಿ ಹೊಸತನ ತಂದಿದ್ದಾರೆ.",
            "Natural Dyes", "ನೈಸರ್ಗಿಕ ಬಣ್ಣಗಳು", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?q=80&w=400&auto=format&fit=crop",
            "gayathri@upi",
            12.6480, 77.1950
        ),
        Artisan(
            "111111", "Lakshmi", "ಲಕ್ಷ್ಮಿ", 5.0f, "40 Years", "೪೦ ವರ್ಷ",
            "A living legend in Channapatna. She has trained generations of artisans in the traditional polishing techniques.",
            "ಚನ್ನಪಟ್ಟಣದ ಹಿರಿಯ ಕಲಾವಿದರು. ಸಾಂಪ್ರದಾಯಿಕ ಹೊಳಪು ನೀಡುವ ತಂತ್ರಗಳಲ್ಲಿ ನೂರಾರು ಜನರಿಗೆ ತರಬೇತಿ ನೀಡಿದ್ದಾರೆ.",
            "Polishing Expert", "ಹೊಳಪು ನೀಡುವ ತಜ್ಞರು", "https://images.unsplash.com/photo-1573496359142-b8d87734a5a2?q=80&w=400&auto=format&fit=crop",
            "lakshmi@upi",
            12.6600, 77.2050
        )
    )

    fun getArtisanByToyId(id: String): Artisan? {
        return artisans.find { it.id == id }
    }
}
